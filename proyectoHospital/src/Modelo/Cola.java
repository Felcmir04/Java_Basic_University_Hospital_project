
package Modelo;


public class Cola {
    private Nodo cabeza;
    private Nodo cola;

    public Cola() {
        cabeza = null;
        cola = null;
    }

    
    public void encolar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            cola = nuevo;
        }
    }
    public Object desencolar() {
        if (cabeza == null) {
            return null;
        }

        Object dato = cabeza.getDato();
        cabeza = cabeza.getSiguiente();

        if (cabeza == null) {
            cola = null;
        }

        return dato;
    }
    public boolean estaVacia() {
        return cabeza == null;
    }

    public Nodo getCabeza() {
        return cabeza;
    }

    public Nodo getCola() {
        return cola;
    }
}
