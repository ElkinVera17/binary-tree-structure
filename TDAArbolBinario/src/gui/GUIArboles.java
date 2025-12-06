package gui;

import arbolBinario.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.regex.Pattern;
import java.util.Stack;

public class GUIArboles extends JFrame {
    private ArbolBinario arbolNormal;
    private ArbolExpresiones arbolExpresiones;
    
    // Componentes para árbol normal
    private JTextField txtValorNormal;
    private JButton btnAgregarIzq, btnAgregarDer, btnEliminar, btnEstablecerRaiz;
    private JTextArea txtRecorridos;
    private JLabel lblInfoArbol;
    private JComboBox<String> comboNodos;
    private PanelArbol panelVisualArbol;
    
    // Componentes para árbol de expresiones
    private JTextField txtExpresion;
    private JTextArea txtResultadoExpresion;
    private JButton btnEvaluarExpresion;
    private PanelArbolExpresion panelVisualExpresion;
    
    // Lista de nodos para referencia
    private java.util.List<Nodo> listaNodos;
    private Nodo nodoSeleccionado;
    
    public GUIArboles() {
        super("Sistema de Árboles Binarios");
        initComponents();
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        // Inicializar estructuras
        arbolNormal = new ArbolBinario();
        arbolExpresiones = new ArbolExpresiones();
        listaNodos = new java.util.ArrayList<>();
        
        // Crear JTabbedPane principal
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Panel para árbol binario normal
        JPanel panelArbolNormal = crearPanelArbolNormal();
        tabbedPane.addTab("Árbol Binario", panelArbolNormal);
        
        // Panel para árbol de expresiones
        JPanel panelArbolExpresiones = crearPanelArbolExpresiones();
        tabbedPane.addTab("Árbol de Expresiones", panelArbolExpresiones);
        
        // Configurar layout principal
        setLayout(new BorderLayout());
        add(tabbedPane, BorderLayout.CENTER);
        
        // Inicializar árboles
        arbolNormal = new ArbolBinario();
        arbolExpresiones = new ArbolExpresiones();
    }
    
    private JPanel crearPanelArbolNormal() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // ===== PANEL SUPERIOR: CONTROLES =====
        JPanel panelControles = new JPanel(new GridBagLayout());
        panelControles.setBorder(BorderFactory.createTitledBorder("Controles del Árbol"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Fila 1: Ingreso de valor
        gbc.gridx = 0; gbc.gridy = 0;
        panelControles.add(new JLabel("Valor del Nodo:"), gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 2;
        txtValorNormal = new JTextField(15);
        panelControles.add(txtValorNormal, gbc);
        
        // Fila 2: Selección de nodo padre
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panelControles.add(new JLabel("Nodo Padre:"), gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 2;
        comboNodos = new JComboBox<>();
        comboNodos.addItem("(Nueva Raíz)");
        panelControles.add(comboNodos, gbc);
        
        // Fila 3: Botones de acción
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        btnEstablecerRaiz = new JButton("Establecer Raíz");
        btnEstablecerRaiz.addActionListener(e -> establecerRaiz());
        panelControles.add(btnEstablecerRaiz, gbc);
        
        gbc.gridx = 1;
        btnAgregarIzq = new JButton("Agregar Izquierdo");
        btnAgregarIzq.addActionListener(e -> agregarNodo(true));
        panelControles.add(btnAgregarIzq, gbc);
        
        gbc.gridx = 2;
        btnAgregarDer = new JButton("Agregar Derecho");
        btnAgregarDer.addActionListener(e -> agregarNodo(false));
        panelControles.add(btnAgregarDer, gbc);
        
        gbc.gridx = 3;
        btnEliminar = new JButton("Eliminar Nodo");
        btnEliminar.addActionListener(e -> eliminarNodo());
        panelControles.add(btnEliminar, gbc);
        
        // Fila 4: Información
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4;
        lblInfoArbol = new JLabel("Árbol vacío. Establezca una raíz primero.");
        panelControles.add(lblInfoArbol, gbc);
        
        // ===== PANEL CENTRAL IZQUIERDO: VISUALIZACIÓN DEL ÁRBOL =====
        panelVisualArbol = new PanelArbol();
        panelVisualArbol.setPreferredSize(new Dimension(500, 400));
        panelVisualArbol.setBorder(BorderFactory.createTitledBorder("Visualización del Árbol"));
        
        // ===== PANEL CENTRAL DERECHO: RECORRIDOS =====
        JPanel panelDerecho = new JPanel(new BorderLayout());
        
        JPanel panelBotonesRecorridos = new JPanel(new FlowLayout());
        JButton btnMostrarRecorridos = new JButton("Mostrar Recorridos");
        btnMostrarRecorridos.addActionListener(e -> mostrarRecorridos());
        panelBotonesRecorridos.add(btnMostrarRecorridos);
        
        JButton btnLimpiar = new JButton("Limpiar Árbol");
        btnLimpiar.addActionListener(e -> limpiarArbol());
        panelBotonesRecorridos.add(btnLimpiar);
        
        panelDerecho.add(panelBotonesRecorridos, BorderLayout.NORTH);
        
        txtRecorridos = new JTextArea(15, 30);
        txtRecorridos.setEditable(false);
        txtRecorridos.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollRecorridos = new JScrollPane(txtRecorridos);
        scrollRecorridos.setBorder(BorderFactory.createTitledBorder("Recorridos y Niveles"));
        panelDerecho.add(scrollRecorridos, BorderLayout.CENTER);
        
        // ===== ORGANIZAR PANELES =====
        JPanel panelCentral = new JPanel(new GridLayout(1, 2, 10, 10));
        panelCentral.add(panelVisualArbol);
        panelCentral.add(panelDerecho);
        
        panel.add(panelControles, BorderLayout.NORTH);
        panel.add(panelCentral, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelArbolExpresiones() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // ===== PANEL SUPERIOR: ENTRADA DE EXPRESIÓN =====
        JPanel panelSuperior = new JPanel(new GridBagLayout());
        panelSuperior.setBorder(BorderFactory.createTitledBorder("Expresión Matemática"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Instrucciones
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        JLabel lblInstrucciones = new JLabel(
            "<html><b>Ingrese expresión matemática con:</b><br>" +
            "- Números: 0-9 y punto decimal (ej: 3.14)<br>" +
            "- Operadores: + - * /<br>" +
            "- Paréntesis: ( ) para agrupar<br>" +
            "<b>Ejemplos:</b> (3+4)*5, 2*(3+4)/2, 1.5+2.5*3</html>");
        panelSuperior.add(lblInstrucciones, gbc);
        
        // Campo para expresión
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panelSuperior.add(new JLabel("Expresión:"), gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 1;
        txtExpresion = new JTextField(25);
        panelSuperior.add(txtExpresion, gbc);
        
        gbc.gridx = 2;
        btnEvaluarExpresion = new JButton("Evaluar Expresión");
        btnEvaluarExpresion.addActionListener(e -> evaluarExpresion());
        panelSuperior.add(btnEvaluarExpresion, gbc);
        
        // ===== PANEL CENTRAL: VISUALIZACIÓN Y RESULTADOS =====
        JPanel panelCentral = new JPanel(new GridLayout(1, 2, 10, 10));
        
        // Panel izquierdo: Visualización del árbol de expresión
        panelVisualExpresion = new PanelArbolExpresion();
        panelVisualExpresion.setBorder(BorderFactory.createTitledBorder("Árbol de la Expresión"));
        panelCentral.add(panelVisualExpresion);
        
        // Panel derecho: Resultados
        JPanel panelResultados = new JPanel(new BorderLayout());
        txtResultadoExpresion = new JTextArea(15, 30);
        txtResultadoExpresion.setEditable(false);
        txtResultadoExpresion.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollResultado = new JScrollPane(txtResultadoExpresion);
        scrollResultado.setBorder(BorderFactory.createTitledBorder("Resultados y Recorridos"));
        panelResultados.add(scrollResultado, BorderLayout.CENTER);
        panelCentral.add(panelResultados);
        
        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(panelCentral, BorderLayout.CENTER);
        
        return panel;
    }
    
    // ===== MÉTODOS PARA ÁRBOL NORMAL =====
    
    private void establecerRaiz() {
        String valor = txtValorNormal.getText().trim();
        
        if (valor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un valor para la raíz");
            return;
        }
        
        arbolNormal = new ArbolBinario(new Nodo(valor));
        nodoSeleccionado = arbolNormal.raizArbol();
        listaNodos.clear();
        listaNodos.add(nodoSeleccionado);
        
        actualizarComboNodos();
        panelVisualArbol.repaint();
        lblInfoArbol.setText("Raíz establecida: " + valor);
    }
    
    private void agregarNodo(boolean esIzquierdo) {
        String valor = txtValorNormal.getText().trim();
        
        if (valor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un valor para el nodo");
            return;
        }
        
        if (arbolNormal.esVacio()) {
            JOptionPane.showMessageDialog(this, "Primero establezca una raíz");
            return;
        }
        
        String padreSeleccionado = (String) comboNodos.getSelectedItem();
        Nodo nodoPadre = null;
        
        if (padreSeleccionado.equals("(Nueva Raíz)")) {
            nodoPadre = arbolNormal.raizArbol();
        } else {
            // Buscar el nodo padre en la lista
            for (Nodo n : listaNodos) {
                if (n.valorNodo().toString().equals(padreSeleccionado)) {
                    nodoPadre = n;
                    break;
                }
            }
        }
        
        if (nodoPadre == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un nodo padre válido");
            return;
        }
        
        Nodo nuevoNodo = new Nodo(valor);
        listaNodos.add(nuevoNodo);
        
        if (esIzquierdo) {
            if (nodoPadre.subarbolIzdo() == null) {
                nodoPadre.ramaIzdo(nuevoNodo);
            } else {
                int opcion = JOptionPane.showConfirmDialog(this, 
                    "El hijo izquierdo ya existe. ¿Reemplazar?", 
                    "Confirmar", JOptionPane.YES_NO_OPTION);
                if (opcion == JOptionPane.YES_OPTION) {
                    nodoPadre.ramaIzdo(nuevoNodo);
                }
            }
        } else {
            if (nodoPadre.subarbolDcho() == null) {
                nodoPadre.ramaDcho(nuevoNodo);
            } else {
                int opcion = JOptionPane.showConfirmDialog(this, 
                    "El hijo derecho ya existe. ¿Reemplazar?", 
                    "Confirmar", JOptionPane.YES_NO_OPTION);
                if (opcion == JOptionPane.YES_OPTION) {
                    nodoPadre.ramaDcho(nuevoNodo);
                }
            }
        }
        
        actualizarComboNodos();
        txtValorNormal.setText("");
        panelVisualArbol.repaint();
        lblInfoArbol.setText("Nodo '" + valor + "' agregado como hijo " + 
                           (esIzquierdo ? "izquierdo" : "derecho") + " de '" + 
                           nodoPadre.valorNodo() + "'");
    }
    
    private void eliminarNodo() {
        String seleccionado = (String) comboNodos.getSelectedItem();
        
        if (seleccionado.equals("(Nueva Raíz)")) {
            JOptionPane.showMessageDialog(this, "Seleccione un nodo para eliminar");
            return;
        }
        
        Nodo nodoAEliminar = null;
        for (Nodo n : listaNodos) {
            if (n.valorNodo().toString().equals(seleccionado)) {
                nodoAEliminar = n;
                break;
            }
        }
        
        if (nodoAEliminar == null) {
            JOptionPane.showMessageDialog(this, "Nodo no encontrado");
            return;
        }
        
        if (nodoAEliminar == arbolNormal.raizArbol()) {
            int opcion = JOptionPane.showConfirmDialog(this, 
                "¿Eliminar la raíz y todo el árbol?", 
                "Confirmar", JOptionPane.YES_NO_OPTION);
            if (opcion == JOptionPane.YES_OPTION) {
                arbolNormal = new ArbolBinario();
                listaNodos.clear();
                nodoSeleccionado = null;
            }
        } else {
            eliminarNodoRecursivo(arbolNormal.raizArbol(), nodoAEliminar);
            listaNodos.remove(nodoAEliminar);
        }
        
        actualizarComboNodos();
        panelVisualArbol.repaint();
        lblInfoArbol.setText("Nodo '" + seleccionado + "' eliminado");
    }
    
    private boolean eliminarNodoRecursivo(Nodo actual, Nodo objetivo) {
        if (actual == null) return false;
        
        if (actual.subarbolIzdo() == objetivo) {
            actual.ramaIzdo(null);
            return true;
        }
        
        if (actual.subarbolDcho() == objetivo) {
            actual.ramaDcho(null);
            return true;
        }
        
        return eliminarNodoRecursivo(actual.subarbolIzdo(), objetivo) ||
               eliminarNodoRecursivo(actual.subarbolDcho(), objetivo);
    }
    
    private void actualizarComboNodos() {
        comboNodos.removeAllItems();
        comboNodos.addItem("(Nueva Raíz)");
        
        if (!arbolNormal.esVacio()) {
            agregarNodosAlCombo(arbolNormal.raizArbol());
        }
    }
    
    private void agregarNodosAlCombo(Nodo nodo) {
        if (nodo != null) {
            comboNodos.addItem(nodo.valorNodo().toString());
            agregarNodosAlCombo(nodo.subarbolIzdo());
            agregarNodosAlCombo(nodo.subarbolDcho());
        }
    }
    
    private void mostrarRecorridos() {
        if (arbolNormal.esVacio()) {
            txtRecorridos.setText("El árbol está vacío");
            return;
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("=== INFORMACIÓN DEL ÁRBOL ===\n\n");
        
        // Información básica
        sb.append("RAÍZ: ").append(arbolNormal.raizArbol().valorNodo()).append("\n");
        sb.append("PROFUNDIDAD: ").append(calcularProfundidad(arbolNormal.raizArbol())).append("\n");
        sb.append("TOTAL NODOS: ").append(contarNodos(arbolNormal.raizArbol())).append("\n\n");
        
        // Niveles del árbol
        sb.append("=== NIVELES DEL ÁRBOL ===\n");
        sb.append("(Nivel 1 = Raíz)\n");
        sb.append("-------------------\n");
        mostrarNivelesRecursivo(arbolNormal.raizArbol(), 1, sb);
        sb.append("\n");
        
        // Recorridos
        sb.append("=== RECORRIDOS ===\n\n");
        
        sb.append("PREORDEN (Raíz-Izquierda-Derecha):\n");
        sb.append(obtenerRecorridoPreorden()).append("\n\n");
        
        sb.append("INORDEN (Izquierda-Raíz-Derecha):\n");
        sb.append(obtenerRecorridoInorden()).append("\n\n");
        
        sb.append("POSTORDEN (Izquierda-Derecha-Raíz):\n");
        sb.append(obtenerRecorridoPostorden()).append("\n");
        
        txtRecorridos.setText(sb.toString());
    }
    
    private void mostrarNivelesRecursivo(Nodo nodo, int nivel, StringBuilder sb) {
        if (nodo != null) {
            sb.append("Nivel ").append(nivel).append(": ").append(nodo.valorNodo()).append("\n");
            mostrarNivelesRecursivo(nodo.subarbolIzdo(), nivel + 1, sb);
            mostrarNivelesRecursivo(nodo.subarbolDcho(), nivel + 1, sb);
        }
    }
    
    private int calcularProfundidad(Nodo nodo) {
        if (nodo == null) return 0;
        int profundidadIzq = calcularProfundidad(nodo.subarbolIzdo());
        int profundidadDer = calcularProfundidad(nodo.subarbolDcho());
        return Math.max(profundidadIzq, profundidadDer) + 1;
    }
    
    private int contarNodos(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + contarNodos(nodo.subarbolIzdo()) + contarNodos(nodo.subarbolDcho());
    }
    
    private String obtenerRecorridoPreorden() {
        StringBuilder sb = new StringBuilder();
        preordenString(arbolNormal.raizArbol(), sb);
        return sb.toString();
    }
    
    private String obtenerRecorridoInorden() {
        StringBuilder sb = new StringBuilder();
        inordenString(arbolNormal.raizArbol(), sb);
        return sb.toString();
    }
    
    private String obtenerRecorridoPostorden() {
        StringBuilder sb = new StringBuilder();
        postordenString(arbolNormal.raizArbol(), sb);
        return sb.toString();
    }
    
    private void preordenString(Nodo r, StringBuilder sb) {
        if (r != null) {
            sb.append(r.valorNodo()).append(" ");
            preordenString(r.subarbolIzdo(), sb);
            preordenString(r.subarbolDcho(), sb);
        }
    }
    
    private void inordenString(Nodo r, StringBuilder sb) {
        if (r != null) {
            inordenString(r.subarbolIzdo(), sb);
            sb.append(r.valorNodo()).append(" ");
            inordenString(r.subarbolDcho(), sb);
        }
    }
    
    private void postordenString(Nodo r, StringBuilder sb) {
        if (r != null) {
            postordenString(r.subarbolIzdo(), sb);
            postordenString(r.subarbolDcho(), sb);
            sb.append(r.valorNodo()).append(" ");
        }
    }
    
    private void limpiarArbol() {
        int opcion = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de limpiar todo el árbol?", 
            "Confirmar", JOptionPane.YES_NO_OPTION);
        
        if (opcion == JOptionPane.YES_OPTION) {
            arbolNormal = new ArbolBinario();
            listaNodos.clear();
            nodoSeleccionado = null;
            actualizarComboNodos();
            panelVisualArbol.repaint();
            txtRecorridos.setText("");
            lblInfoArbol.setText("Árbol limpiado");
        }
    }
    
    // ===== MÉTODOS PARA ÁRBOL DE EXPRESIONES =====
    
    private void evaluarExpresion() {
        String expresion = txtExpresion.getText().trim();
        
        if (expresion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese una expresión");
            return;
        }
        
        // Validar expresión
        if (!validarExpresion(expresion)) {
            JOptionPane.showMessageDialog(this, 
                "Expresión inválida. Use solo números, operadores (+, -, *, /) y paréntesis.");
            return;
        }
        
        try {
            // Construir árbol de expresiones
            NodoExpresion raizExpresion = construirArbolExpresion(expresion);
            arbolExpresiones = new ArbolExpresiones(raizExpresion);
            
            // Evaluar expresión
            double resultado = evaluarArbolExpresion(raizExpresion);
            
            // Mostrar resultados
            StringBuilder sb = new StringBuilder();
            sb.append("=== ÁRBOL DE EXPRESIONES ===\n\n");
            
            sb.append("EXPRESIÓN ORIGINAL: ").append(expresion).append("\n");
            sb.append("RESULTADO: ").append(String.format("%.4f", resultado)).append("\n\n");
            
            sb.append("=== RECORRIDOS ===\n\n");
            sb.append("RECORRIDO PREFIJO (Notación Polaca):\n");
            sb.append(arbolExpresiones.preorden()).append("\n\n");
            
            sb.append("RECORRIDO INFIJO (Notación Algebraica):\n");
            sb.append(arbolExpresiones.inorden()).append("\n\n");
            
            sb.append("RECORRIDO POSTFIJO (Notación Polaca Inversa):\n");
            sb.append(arbolExpresiones.postorden()).append("\n\n");
            
            sb.append("=== ESTRUCTURA DEL ÁRBOL ===\n");
            sb.append("(Gira 90° a la izquierda para visualizar)\n");
            sb.append("----------------------------\n");
            arbolExpresiones.imprimirArbolGrafico(sb);
            
            txtResultadoExpresion.setText(sb.toString());
            
            // Actualizar panel visual
            panelVisualExpresion.setRaizExpresion(raizExpresion);
            panelVisualExpresion.repaint();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            txtResultadoExpresion.setText("Error al procesar la expresión:\n" + e.getMessage());
        }
    }
    
    private boolean validarExpresion(String expresion) {
        // Validar caracteres permitidos
        String patronCaracteres = "^[0-9\\+\\-\\*/\\s\\.\\(\\)]+$";
        if (!Pattern.matches(patronCaracteres, expresion)) {
            return false;
        }
        
        // Validar paréntesis balanceados
        Stack<Character> pila = new Stack<>();
        for (char c : expresion.toCharArray()) {
            if (c == '(') {
                pila.push(c);
            } else if (c == ')') {
                if (pila.isEmpty()) return false;
                pila.pop();
            }
        }
        
        return pila.isEmpty();
    }
    
    private NodoExpresion construirArbolExpresion(String expresion) {
        // Eliminar espacios
        expresion = expresion.replaceAll("\\s+", "");
        
        return construirArbolExpresionRecursivo(expresion);
    }
    
    private NodoExpresion construirArbolExpresionRecursivo(String expresion) {
        // Eliminar paréntesis exteriores si existen
        expresion = eliminarParentesisExteriores(expresion);
        
        // Si la expresión es solo un paréntesis
        if (expresion.equals("(") || expresion.equals(")")) {
            return new NodoExpresion(expresion, null, null);
        }
        
        // Buscar operador con menor precedencia fuera de paréntesis
        int mejorIndice = -1;
        int mejorPrecedencia = Integer.MAX_VALUE;
        int parentesis = 0;
        
        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);
            
            if (c == '(') parentesis++;
            else if (c == ')') parentesis--;
            else if (parentesis == 0 && esOperador(c)) {
                int precedencia = precedenciaOperador(c);
                if (precedencia <= mejorPrecedencia) {
                    mejorPrecedencia = precedencia;
                    mejorIndice = i;
                }
            }
        }
        
        if (mejorIndice != -1) {
            // Encontramos un operador
            String izquierda = expresion.substring(0, mejorIndice);
            String derecha = expresion.substring(mejorIndice + 1);
            char operador = expresion.charAt(mejorIndice);
            
            NodoExpresion nodoIzq = construirArbolExpresionRecursivo(izquierda);
            NodoExpresion nodoDer = construirArbolExpresionRecursivo(derecha);
            
            return new NodoExpresion(String.valueOf(operador), nodoIzq, nodoDer);
        } else {
            // No hay operadores, es un número o paréntesis
            return new NodoExpresion(expresion, null, null);
        }
    }
    
    private String eliminarParentesisExteriores(String expresion) {
        while (expresion.startsWith("(") && expresion.endsWith(")")) {
            int parentesis = 0;
            boolean parentesisExteriores = true;
            
            for (int i = 0; i < expresion.length(); i++) {
                char c = expresion.charAt(i);
                if (c == '(') parentesis++;
                else if (c == ')') {
                    parentesis--;
                    if (parentesis == 0 && i < expresion.length() - 1) {
                        parentesisExteriores = false;
                        break;
                    }
                }
            }
            
            if (parentesisExteriores) {
                expresion = expresion.substring(1, expresion.length() - 1);
            } else {
                break;
            }
        }
        
        return expresion;
    }
    
    private boolean esOperador(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }
    
    private int precedenciaOperador(char operador) {
        if (operador == '+' || operador == '-') return 1;
        if (operador == '*' || operador == '/') return 2;
        return 0;
    }
    
    private double evaluarArbolExpresion(NodoExpresion nodo) {
        if (nodo == null) return 0;
        
        if (nodo.getIzdo() == null && nodo.getDcho() == null) {
            // Es un número
            try {
                return Double.parseDouble(nodo.getValor());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Número inválido: " + nodo.getValor());
            }
        }
        
        double izq = evaluarArbolExpresion(nodo.getIzdo());
        double der = evaluarArbolExpresion(nodo.getDcho());
        
        switch (nodo.getValor()) {
            case "+": return izq + der;
            case "-": return izq - der;
            case "*": return izq * der;
            case "/": 
                if (Math.abs(der) < 0.000001) {
                    throw new ArithmeticException("División por cero");
                }
                return izq / der;
            default: 
                throw new IllegalArgumentException("Operador inválido: " + nodo.getValor());
        }
    }
    
    // ===== CLASES INTERNAS PARA VISUALIZACIÓN =====
    
    class PanelArbol extends JPanel {
        private static final int RADIO = 25;
        private static final int ESPACIO_VERTICAL = 80;
        private static final int ESPACIO_HORIZONTAL = 50;
        
        public PanelArbol() {
            setBackground(Color.WHITE);
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            
            if (arbolNormal != null && !arbolNormal.esVacio()) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                                   RenderingHints.VALUE_ANTIALIAS_ON);
                
                dibujarArbol(g2d, arbolNormal.raizArbol(), 
                           getWidth() / 2, 50, getWidth() / 4);
            }
        }
        
        private void dibujarArbol(Graphics2D g, Nodo nodo, int x, int y, int espacio) {
            if (nodo == null) return;
            
            // Dibujar conexiones primero (para que queden detrás de los círculos)
            if (nodo.subarbolIzdo() != null) {
                g.setColor(Color.BLACK);
                g.drawLine(x, y, x - espacio, y + ESPACIO_VERTICAL);
                dibujarArbol(g, nodo.subarbolIzdo(), x - espacio, y + ESPACIO_VERTICAL, espacio / 2);
            }
            
            if (nodo.subarbolDcho() != null) {
                g.setColor(Color.BLACK);
                g.drawLine(x, y, x + espacio, y + ESPACIO_VERTICAL);
                dibujarArbol(g, nodo.subarbolDcho(), x + espacio, y + ESPACIO_VERTICAL, espacio / 2);
            }
            
            // Dibujar círculo del nodo
            g.setColor(Color.CYAN);
            g.fillOval(x - RADIO, y - RADIO, RADIO * 2, RADIO * 2);
            g.setColor(Color.BLACK);
            g.drawOval(x - RADIO, y - RADIO, RADIO * 2, RADIO * 2);
            
            // Dibujar valor
            String valor = nodo.valorNodo().toString();
            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth(valor);
            int textHeight = fm.getHeight();
            
            g.setColor(Color.BLACK);
            g.drawString(valor, x - textWidth / 2, y + textHeight / 4);
            
            // Resaltar nodo seleccionado
            if (comboNodos.getSelectedItem() != null && 
                comboNodos.getSelectedItem().equals(valor)) {
                g.setColor(Color.RED);
                g.drawOval(x - RADIO - 3, y - RADIO - 3, RADIO * 2 + 6, RADIO * 2 + 6);
            }
        }
    }
    
    class PanelArbolExpresion extends JPanel {
        private NodoExpresion raizExpresion;
        private static final int RADIO = 20;
        private static final int ESPACIO_VERTICAL = 60;
        
        public PanelArbolExpresion() {
            setBackground(Color.WHITE);
            raizExpresion = null;
        }
        
        public void setRaizExpresion(NodoExpresion raiz) {
            this.raizExpresion = raiz;
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            
            if (raizExpresion != null) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                                   RenderingHints.VALUE_ANTIALIAS_ON);
                
                dibujarArbolExpresion(g2d, raizExpresion, 
                                    getWidth() / 2, 50, getWidth() / 4);
            } else {
                // Mostrar mensaje cuando no hay árbol
                g.setColor(Color.GRAY);
                g.drawString("Ingrese una expresión y haga clic en 'Evaluar'", 
                           getWidth() / 2 - 100, getHeight() / 2);
            }
        }
        
        private void dibujarArbolExpresion(Graphics2D g, NodoExpresion nodo, int x, int y, int espacio) {
            if (nodo == null) return;
            
            // Dibujar conexiones
            if (nodo.getIzdo() != null) {
                g.setColor(Color.BLACK);
                g.drawLine(x, y, x - espacio, y + ESPACIO_VERTICAL);
                dibujarArbolExpresion(g, nodo.getIzdo(), x - espacio, y + ESPACIO_VERTICAL, espacio / 2);
            }
            
            if (nodo.getDcho() != null) {
                g.setColor(Color.BLACK);
                g.drawLine(x, y, x + espacio, y + ESPACIO_VERTICAL);
                dibujarArbolExpresion(g, nodo.getDcho(), x + espacio, y + ESPACIO_VERTICAL, espacio / 2);
            }
            
            // Dibujar círculo
            boolean esOperador = esOperador(nodo.getValor());
            boolean esNumero = esNumero(nodo.getValor());
            
            if (esOperador) {
                g.setColor(new Color(255, 200, 200)); // Rosa para operadores
            } else if (esNumero) {
                g.setColor(new Color(200, 255, 200)); // Verde para números
            } else {
                g.setColor(Color.YELLOW); // Amarillo para paréntesis
            }
            
            g.fillOval(x - RADIO, y - RADIO, RADIO * 2, RADIO * 2);
            g.setColor(Color.BLACK);
            g.drawOval(x - RADIO, y - RADIO, RADIO * 2, RADIO * 2);
            
            // Dibujar valor
            String valor = nodo.getValor();
            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth(valor);
            int textHeight = fm.getHeight();
            
            g.setColor(Color.BLACK);
            g.drawString(valor, x - textWidth / 2, y + textHeight / 4);
        }
        
        private boolean esOperador(String valor) {
            if (valor.length() != 1) return false;
            char c = valor.charAt(0);
            return c == '+' || c == '-' || c == '*' || c == '/';
        }
        
        private boolean esNumero(String valor) {
            try {
                Double.parseDouble(valor);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        }
    }
}