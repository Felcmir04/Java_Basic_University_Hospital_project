
package Modelo;


public class Medicina {
    private String Nombre;
    private String tipo;
    private int cantidad;

    public Medicina(String Nombre, String tipo, int cantidad) {
        this.Nombre = Nombre;
        this.tipo = tipo;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
     @Override
    public String toString() {
        return Nombre + " (" + cantidad + ") - Tipo" + tipo;
    }
    
}
