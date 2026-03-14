package Controlador;

import Modelo.*;
import Vista.*;
import java.awt.event.*;
import javax.swing.*;

public class ControladorObservacion implements ActionListener {
    private ListaDoble lista;
    private Vista_Principal vista;
    private Nodo actual;

    public ControladorObservacion(ListaDoble lista, Vista_Principal vista) {
        this.lista = lista;
        this.vista = vista;

        vista.JB_OAgregar.addActionListener(this);
        vista.JB_OEliminar.addActionListener(this);
        vista.JB_OSiguiente.addActionListener(this);
        vista.JB_OAtras.addActionListener(this);
        vista.JB_OMostrar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == vista.JB_OAgregar) {
            agregarPaciente();
        } else if (source == vista.JB_OAtras) {
            mostrarAnterior();
        } else if (source == vista.JB_OSiguiente) {
            mostrarSiguiente();
        } else if (source == vista.JB_OEliminar) {
            darAlta();
        } else if (source == vista.JB_OMostrar) {
            mostrarActual();
        }
    }

    private void agregarPaciente() {
        try {
            String id = vista.JTF_OID.getText().trim();
            String nombre = vista.JTF_ONombre.getText().trim();
            String diagnostico = vista.JTF_ODiagnostico.getText().trim();
            String tratamiento = vista.JTF_OTratamiento.getText().trim();
            String habitacion = vista.JTF_OHabitacion.getText().trim();
            double temperatura = Double.parseDouble(vista.JTF_OTemperatura.getText().trim());

            if (id.isEmpty() || nombre.isEmpty() || diagnostico.isEmpty() || tratamiento.isEmpty() || habitacion.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Por favor llena todos los campos.");
                return;
            }

            PacienteObservacion p = new PacienteObservacion(id, nombre, diagnostico, tratamiento, habitacion, temperatura, 0);
            lista.agregar(p);
            actual = lista.getCola(); 

            limpiarCampos();
            JOptionPane.showMessageDialog(vista, "Paciente agregado correctamente a observación.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "La temperatura está mal ingresada.");
        }
    }

    private void mostrarAnterior() {
        if (actual != null && actual.getAnterior() != null) {
            actual = actual.getAnterior();
            mostrarActual();
        } else {
            JOptionPane.showMessageDialog(vista, "No hay anterior.");
        }
    }

    private void mostrarSiguiente() {
        if (actual != null && actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
            mostrarActual();
        } else {
            JOptionPane.showMessageDialog(vista, "No hay siguiente.");
        }
    }

    private void darAlta() {
        if (actual == null) {
            JOptionPane.showMessageDialog(vista, "No hay paciente seleccionado.");
            return;
        }

        Nodo eliminar = actual;
        Nodo siguiente = eliminar.getSiguiente();
        Nodo anterior = eliminar.getAnterior();

        
        if (anterior != null) anterior.setSiguiente(siguiente);
        else lista.setCabezaInterna(siguiente); 

        if (siguiente != null) siguiente.setAnterior(anterior);
        else lista.setColaInterna(anterior); 

        JOptionPane.showMessageDialog(vista, "Paciente dado de alta.");

        
        if (siguiente != null) {
            actual = siguiente;
        } else if (anterior != null) {
            actual = anterior;
        } else {
            actual = null;
            vista.JTA_PacientesObservacion.setText("");
            return;
        }
    }

    private void mostrarActual() {
        if (actual != null) {
            PacienteObservacion p = (PacienteObservacion) actual.getDato();
            vista.JTA_PacientesObservacion.setText(
                "ID: " + p.getId() + "\n" +
                "Nombre: " + p.getNombre() + "\n" +
                "Diagnóstico: " + p.getDiagnostico() + "\n" +
                "Tratamiento: " + p.getTratamiento() + "\n" +
                "Habitación: " + p.getHabitacion() + "\n" +
                "Temperatura: " + p.getTemperatura()
            );
        } else {
            JOptionPane.showMessageDialog(vista, "No hay pacientes para mostrar.");
        }
    }

    private void limpiarCampos() {
        vista.JTF_OID.setText("");
        vista.JTF_ONombre.setText("");
        vista.JTF_ODiagnostico.setText("");
        vista.JTF_OTratamiento.setText("");
        vista.JTF_OHabitacion.setText("");
        vista.JTF_OTemperatura.setText("");
    }
}
