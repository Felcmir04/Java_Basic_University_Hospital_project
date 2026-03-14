
package Modelo;

public class ListaCircular {
    private Nodo cabeza;

    public Nodo getCabeza() {
        return cabeza;
    }
    public void agregar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            cabeza.setSiguiente(cabeza);
        } else {
            Nodo temp = cabeza;
            while (temp.getSiguiente() != cabeza) {
                temp = temp.getSiguiente();
            }
            temp.setSiguiente(nuevo);
            nuevo.setSiguiente(cabeza);
        }
    }

    public void eliminar(String id) {
        if (cabeza == null) return;

        Nodo actual = cabeza;
        Nodo anterior = null;

        do {
            Medico m = (Medico) actual.getDato();
            if (m.getId().equals(id)) {
                if (anterior == null) { 
                    if (actual.getSiguiente() == cabeza) {
                        cabeza = null;
                    } else {
                        Nodo temp = cabeza;
                        while (temp.getSiguiente() != cabeza) {
                            temp = temp.getSiguiente();
                        }
                        temp.setSiguiente(cabeza.getSiguiente());
                        cabeza = cabeza.getSiguiente();
                    }
                } else {
                    anterior.setSiguiente(actual.getSiguiente());
                    if (actual == cabeza) cabeza = anterior.getSiguiente();
                }
                return;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        } while (actual != cabeza);
    }
}
