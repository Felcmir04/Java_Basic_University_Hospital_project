
package Modelo;

public class ListaCircularDoble {
     private Nodo cabeza;

    public ListaCircularDoble() {
        cabeza = null;
    }

    public void agregar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            cabeza.setSiguiente(cabeza);
            cabeza.setAnterior(cabeza);
        } else {
            Nodo cola = cabeza.getAnterior();
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
        }
    }

    public Nodo getCabeza() {
        return cabeza;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void eliminar(Object dato) {
        if (cabeza == null) return;

        Nodo actual = cabeza;
        do {
            if (actual.getDato().equals(dato)) {
                Nodo ant = actual.getAnterior();
                Nodo sig = actual.getSiguiente();

                ant.setSiguiente(sig);
                sig.setAnterior(ant);

                if (actual == cabeza) {
                    cabeza = sig;
                }

                
                if (cabeza == actual) {
                    cabeza = null;
                }
                return;
            }
            actual = actual.getSiguiente();
        } while (actual != cabeza);
    }
}
