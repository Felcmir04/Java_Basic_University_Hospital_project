
package Modelo;


public class ListaDoble {
    private Nodo cabeza;
    private Nodo cola;
    public ListaDoble() {
        cabeza = null;
        cola = null;
    }
    public void agregar(Object dato) {
        Nodo nuevo = new Nodo(dato);

        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;
        }
    }
    public void mostrarAdelante() {
        Nodo aux = cabeza;
        while (aux != null) {
            System.out.println(aux.getDato());
            aux = aux.getSiguiente();
        }
    }
    public void mostrarAtras() {
        Nodo aux = cola;
        while (aux != null) {
            System.out.println(aux.getDato());
            aux = aux.getAnterior();
        }
    }
    public void eliminar(String id) {
    if (cabeza == null) {
        return;
    }

    Nodo actual = cabeza;

    while (actual != null) {
        PacienteObservacion p = (PacienteObservacion) actual.getDato();
        if (p.getId().equals(id)) {
            
            if (actual == cabeza && actual == cola) {
                cabeza = null;
                cola = null;
            }
            
            else if (actual == cabeza) {
                cabeza = cabeza.getSiguiente();
                cabeza.setAnterior(null);
            }
           
            else if (actual == cola) {
                cola = cola.getAnterior();
                cola.setSiguiente(null);
            }
            
            else {
                actual.getAnterior().setSiguiente(actual.getSiguiente());
                actual.getSiguiente().setAnterior(actual.getAnterior());
            }
            return; 
        }
        actual = actual.getSiguiente();
    }
}
    public void setCabezaInterna(Nodo cabeza) {
    this.cabeza = cabeza;
    }

    public void setColaInterna(Nodo cola) {
    this.cola = cola;
    }
    public Nodo getCabeza() {
        return cabeza;
    }

   
    public Nodo getCola() {
        return cola;
    }

   
    public boolean estaVacia() {
        return cabeza == null;
    }
    
    
}
