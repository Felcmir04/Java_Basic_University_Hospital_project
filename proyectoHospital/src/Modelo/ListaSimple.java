
package Modelo;


public class ListaSimple {
    Nodo cabeza;
    
    public ListaSimple(){
        cabeza = null;
    }
    public Nodo getCabeza() {
    return cabeza;
    }
    public void agregar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo aux = cabeza;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
    }

    public void mostrar() {
        Nodo aux = cabeza;
        while (aux != null) {
            System.out.println(aux.getDato());
            aux = aux.getSiguiente();
        }
    }
    public boolean eliminar(String id) {
    if (cabeza == null) {
        return false; 
    }
    if (((Paciente)cabeza.getDato()).getId().equalsIgnoreCase(id)) {
        cabeza = cabeza.getSiguiente();
        return true;
    }
    Nodo actual = cabeza;
    while (actual.getSiguiente() != null) {
        Paciente siguientePaciente = (Paciente) actual.getSiguiente().getDato();
        if (siguientePaciente.getId().equalsIgnoreCase(id)) {
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
            return true;
        }
        actual = actual.getSiguiente();
    }

    return false; 
}
}
