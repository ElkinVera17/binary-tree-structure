package tipopila;

public class PilaLista<T> {
    private NodoPila<T> cima;
    
    public PilaLista() {
        cima = null;
    }

    public void pushPila(T elemento) {
        NodoPila<T> nuevo = new NodoPila<>(elemento);
        nuevo.setSiguiente(cima);
        cima = nuevo;
    }

    public boolean pilaVacia() {
        return cima == null;
    }

    public T popPila() throws Exception {
        if (pilaVacia()) {
            throw new Exception("PILA VACIA, NO SE PUEDE EXTRAER");
        }
        T aux = cima.getElemento();
        cima = cima.getSiguiente();
        return aux;
    }

    public void limpiarPila() {
        cima = null;
    }
}