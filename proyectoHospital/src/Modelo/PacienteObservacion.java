
package Modelo;


public class PacienteObservacion {
    private String id;                  
    private String nombre;             
    private String diagnostico;         
    private String tratamiento;                         
    private String habitacion;          
    private double temperatura;        
    private int frecuenciaCardiaca;           

    public PacienteObservacion(String id, String nombre, String diagnostico, 
            String tratamiento, String habitacion, double temperatura, 
            int frecuenciaCardiaca) {
        this.id = id;
        this.nombre = nombre;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.habitacion = habitacion;
        this.temperatura = temperatura;
        this.frecuenciaCardiaca = frecuenciaCardiaca;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(String habitacion) {
        this.habitacion = habitacion;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public int getFrecuenciaCardiaca() {
        return frecuenciaCardiaca;
    }

    public void setFrecuenciaCardiaca(int frecuenciaCardiaca) {
        this.frecuenciaCardiaca = frecuenciaCardiaca;
    }
      @Override
    public String toString() {
        return nombre + " (" + diagnostico + ") - Habitación " + habitacion;
    }
    
}
