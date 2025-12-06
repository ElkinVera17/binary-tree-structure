package arbolBinario;

public class ArbolBinario {

    protected Nodo raiz;

    public ArbolBinario() {
        raiz = null;
    }

    public ArbolBinario(Nodo raiz) {
        this.raiz = raiz;
    }

    public Nodo raizArbol() {
        return raiz;
    }

    public boolean esVacio() {
        return raiz == null;
    }

    public static Nodo nuevoArbol(Nodo ramaIzqda, Object dato, Nodo ramaDrcha) {
        return new Nodo(ramaIzqda, dato, ramaDrcha);
    }

    // ==== RECORRIDOS ====

    public static void preorden(Nodo r) {
        if (r != null) {
            System.out.print(r.valorNodo() + " ");
            preorden(r.subarbolIzdo());
            preorden(r.subarbolDcho());
        }
    }

    public static void inorden(Nodo r) {
        if (r != null) {
            inorden(r.subarbolIzdo());
            System.out.print(r.valorNodo() + " ");
            inorden(r.subarbolDcho());
        }
    }

    public static void postorden(Nodo r) {
        if (r != null) {
            postorden(r.subarbolIzdo());
            postorden(r.subarbolDcho());
            System.out.print(r.valorNodo() + " ");
        }
    }

    // ==== IMPRESIÓN GRÁFICA DEL ÁRBOL ====

    public static void imprimirArbol(Nodo r) {
        imprimirArbol(r, 0);
    }

    private static void imprimirArbol(Nodo r, int nivel) {
        if (r == null) return;

        // Imprimir derecha
        imprimirArbol(r.subarbolDcho(), nivel + 1);

        // Sangría
        for (int i = 0; i < nivel; i++) {
            System.out.print("    ");
        }

        // Nodo
        System.out.println(r.valorNodo());

        // Imprimir izquierda
        imprimirArbol(r.subarbolIzdo(), nivel + 1);
    }
}
