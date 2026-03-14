
package Modelo;

public class Medico {
    private String idM;
    private String nombreM;
    private String especialidad;
    private String turno; 

    public Medico(String id, String nombre, String especialidad, String turno) {
        this.idM = id;
        this.nombreM = nombre;
        this.especialidad = especialidad;
        this.turno = turno;
    }

    public String getId() { 
        return idM; }
    public String getNombre() { 
        return nombreM; }
    public String getEspecialidad() { 
        return especialidad; }
    public String getTurno() { 
        return turno; }

    @Override
    public String toString() {
        return idM +nombreM + " (" + especialidad + " - " + turno + ")";
    } 
}
