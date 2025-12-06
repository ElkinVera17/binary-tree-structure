package tipopila;

public class NodoPila<T> {
    private T elemento;
    private NodoPila<T> siguiente;

    public NodoPila(T elemento) {
        this.elemento = elemento;
        this.siguiente = null;
    }

    public T getElemento() {
        return elemento;
    }
    
    public void setElemento(T elemento) {
        this.elemento = elemento;
    }
    
    public NodoPila<T> getSiguiente() {
        return siguiente;
    }
    
    public void setSiguiente(NodoPila<T> siguiente) {
        this.siguiente = siguiente;
    }
}