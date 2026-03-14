
package Modelo;

public class Pila {
    private Nodo cabeza;
    private Nodo cola;
    
     public Pila() {
        cabeza = null;
        cola = null;
    }
    public void agregar (Object Dato){
        Nodo nuevo = new Nodo(Dato);
        nuevo.setSiguiente(cabeza);
        cabeza = nuevo;
        if (cola == null){
            cola = cabeza;
        }
    }
    public Object eliminar (){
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
