
package Modelo;

public class Paciente {
    private String id;
    private String nombre;
    private int edad;
    private String genero;
    private String motivo;
    private String fechaIngreso;
    private String horaIngreso;
    private String prioridad;

    public Paciente(String id, String nombre, int edad, String genero,
                    String motivo, String fechaIngreso, String horaIngreso, String prioridad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.genero = genero;
        this.motivo = motivo;
        this.fechaIngreso = fechaIngreso;
        this.horaIngreso = horaIngreso;
        this.prioridad = prioridad;
    }

    public String getId() {
        return id; }
    public String getNombre() {
        return nombre; }
    public int getEdad() {
        return edad; }
    public String getGenero() {
        return genero; }
    public String getMotivo() {
        return motivo; }
    public String getFechaIngreso() {
        return fechaIngreso; }
    public String getHoraIngreso() {
        return horaIngreso; }
    public String getPrioridad() {
        return prioridad; }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + prioridad + ")";
    }
}
