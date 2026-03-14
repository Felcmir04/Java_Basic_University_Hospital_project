
package Controlador;
import Modelo.*;
import Vista.*;
import java.awt.event.*;
import javax.swing.*;

public class ControladorRotacion implements ActionListener {
    private ListaCircularDoble lista;
    private Vista_Principal vista;
    private Nodo actual;
    
    public ControladorRotacion(ListaCircularDoble lista, Vista_Principal vista) {
        this.lista = lista;
        this.vista = vista;
        
        vista.JB_RAnterior.addActionListener(this);
        vista.JB_RSiguiente.addActionListener(this);
        vista.JB_RAgregar.addActionListener(this);
        vista.JB_REliminar.addActionListener(this);
        vista.JB_RMostrar.addActionListener(this); 
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == vista.JB_RAgregar) {
            agregarMedico();
        } else if (src == vista.JB_RAnterior) {
            mostrarAnterior();
        } else if (src == vista.JB_RSiguiente) {
            mostrarSiguiente();
        } else if (src == vista.JB_REliminar) {
            eliminarActual();
        } else if (src == vista.JB_RMostrar) { 
            mostrarActual();
        }
    }

    private void agregarMedico() {
        String id = vista.JTF_RID.getText().trim();
        String nombre = vista.JTF_RNombre.getText().trim();
        String especialidad = vista.JTF_REspecialidad.getText().trim();

        if (id.isEmpty() || nombre.isEmpty() || especialidad.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Por favor completa todos los campos.");
            return;
        }

        Medico m = new Medico(id, nombre, especialidad, null);
        lista.agregar(m);

        if (actual == null)
            actual = lista.getCabeza();

        
        limpiarCampos();
        JOptionPane.showMessageDialog(vista, "Médico agregado correctamente.\nPresiona 'Mostrar' para ver la lista.");
    }

    private void mostrarSiguiente() {
        if (actual != null && !lista.estaVacia()) {
            actual = actual.getSiguiente();
            mostrarActual();
        }
    }

    private void mostrarAnterior() {
        if (actual != null && !lista.estaVacia()) {
            actual = actual.getAnterior();
            mostrarActual();
        }
    }

    private void mostrarActual() {
        if (actual != null) {
            Medico m = (Medico) actual.getDato();
            vista.JTA_RotacionMedica.setText(
                "ID: " + m.getId() + "\n" +
                "Nombre: " + m.getNombre() + "\n" +
                "Especialidad: " + m.getEspecialidad()
            );
        } else {
            vista.JTA_RotacionMedica.setText("No hay médicos registrados.");
        }
    }

    private void eliminarActual() {
        if (actual == null) {
            JOptionPane.showMessageDialog(vista, "No hay médico seleccionado.");
            return;
        }

        Medico m = (Medico) actual.getDato();
        lista.eliminar(m);

        JOptionPane.showMessageDialog(vista, "Médico eliminado de la rotación.");

        if (lista.estaVacia()) {
            actual = null;
            vista.JTA_RotacionMedica.setText("No hay médicos en la rotación.");
        } else {
            actual = lista.getCabeza();
        }
    }

    private void limpiarCampos() {
        vista.JTF_RID.setText("");
        vista.JTF_RNombre.setText("");
        vista.JTF_REspecialidad.setText("");
    }
}