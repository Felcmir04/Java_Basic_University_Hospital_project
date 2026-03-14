
package Modelo;

public class Nodo {
     Object dato;      
     Nodo siguiente;
     Nodo anterior;    

    public Nodo(Object dato) {//constructor
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }

   
    public Object getDato() {
        return dato;
    }

    public void setDato(Object dato) {
        this.dato = dato;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }

    public Nodo getAnterior() {
        return anterior;
    }

    public void setAnterior(Nodo anterior) {
        this.anterior = anterior;
    }
}

