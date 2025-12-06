package arbolBinario;

public class ArbolExpresiones {
    private NodoExpresion raiz;
    
    public ArbolExpresiones() {
        raiz = null;
    }
    
    public ArbolExpresiones(NodoExpresion raiz) {
        this.raiz = raiz;
    }
    
    public void imprimirArbolGrafico(StringBuilder sb) {
        imprimirArbolGrafico(raiz, 0, sb);
    }
    
    private void imprimirArbolGrafico(NodoExpresion nodo, int nivel, StringBuilder sb) {
        if (nodo == null) return;
        
        // Imprimir subárbol derecho
        imprimirArbolGrafico(nodo.getDcho(), nivel + 1, sb);
        
        // Sangría
        for (int i = 0; i < nivel; i++) {
            sb.append("    ");
        }
        
        // Nodo
        sb.append(nodo.getValor()).append("\n");
        
        // Imprimir subárbol izquierdo
        imprimirArbolGrafico(nodo.getIzdo(), nivel + 1, sb);
    }
    
    public String preorden() {
        StringBuilder sb = new StringBuilder();
        preorden(raiz, sb);
        return sb.toString();
    }
    
    private void preorden(NodoExpresion nodo, StringBuilder sb) {
        if (nodo != null) {
            sb.append(nodo.getValor()).append(" ");
            preorden(nodo.getIzdo(), sb);
            preorden(nodo.getDcho(), sb);
        }
    }
    
    public String inorden() {
        StringBuilder sb = new StringBuilder();
        inorden(raiz, sb);
        return sb.toString();
    }
    
    private void inorden(NodoExpresion nodo, StringBuilder sb) {
        if (nodo != null) {
            boolean necesitaParentesis = nodo.getIzdo() != null || nodo.getDcho() != null;
            if (necesitaParentesis) sb.append("(");
            inorden(nodo.getIzdo(), sb);
            sb.append(nodo.getValor()).append(" ");
            inorden(nodo.getDcho(), sb);
            if (necesitaParentesis) sb.append(")");
        }
    }
    
    public String postorden() {
        StringBuilder sb = new StringBuilder();
        postorden(raiz, sb);
        return sb.toString();
    }
    
    private void postorden(NodoExpresion nodo, StringBuilder sb) {
        if (nodo != null) {
            postorden(nodo.getIzdo(), sb);
            postorden(nodo.getDcho(), sb);
            sb.append(nodo.getValor()).append(" ");
        }
    }
}