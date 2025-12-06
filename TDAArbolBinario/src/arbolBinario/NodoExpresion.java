package arbolBinario;

public class NodoExpresion {
    private String valor;
    private NodoExpresion izdo;
    private NodoExpresion dcho;
    
    public NodoExpresion(String valor, NodoExpresion izdo, NodoExpresion dcho) {
        this.valor = valor;
        this.izdo = izdo;
        this.dcho = dcho;
    }
    public static NodoExpresion nuevoNodoExpresion(String valor, NodoExpresion izdo, NodoExpresion dcho) {
        return new NodoExpresion(valor, izdo, dcho);
    }
    public String getValor() {
        return valor;
    }
    
    public NodoExpresion getIzdo() {
        return izdo;
    }
    
    public NodoExpresion getDcho() {
        return dcho;
    }
    
    public void setValor(String valor) {
        this.valor = valor;
    }
    
    public void setIzdo(NodoExpresion izdo) {
        this.izdo = izdo;
    }
    
    public void setDcho(NodoExpresion dcho) {
        this.dcho = dcho;
    }
}