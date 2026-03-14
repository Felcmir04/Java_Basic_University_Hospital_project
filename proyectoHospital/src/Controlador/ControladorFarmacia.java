package Controlador;

import Modelo.*;
import Vista.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ControladorFarmacia implements ActionListener {
    private Cola cola;
    private Vista_Principal vista;

    public ControladorFarmacia(Cola cola, Vista_Principal vista) {
        this.cola = cola;
        this.vista = vista;

        vista.JB_FAgregar.addActionListener(this);
        vista.JB_FMostrar.addActionListener(this);
        vista.JB_FAtender.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == vista.JB_FAgregar) {
            agregarPaciente();
        } else if (src == vista.JB_FMostrar) {
            mostrarCola();
        } else if (src == vista.JB_FAtender) {
            atenderPaciente();
        }
    }
    private void agregarPaciente() {
        String id = vista.JTF_FID.getText().trim();
        String nombre = vista.JTF_FNombre.getText().trim();
        String tratamiento = vista.JTF_FTratamiento.getText().trim();

        if (id.isEmpty() || nombre.isEmpty() || tratamiento.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Por favor llena todos los campos.");
            return;
        }

        
        PacienteObservacion pa = new PacienteObservacion(id, nombre, "", tratamiento, "", 0, 0);
        cola.encolar(pa);

        limpiarCampos();
        JOptionPane.showMessageDialog(vista, "Paciente agregado a la cola de farmacia.");
    }

    private void mostrarCola() {
        DefaultTableModel modelo = (DefaultTableModel) vista.JTB_Farmacia.getModel();
        modelo.setRowCount(0); 

        Nodo temp = cola.getCabeza();
        while (temp != null) {
            PacienteObservacion p = (PacienteObservacion) temp.getDato();
            modelo.addRow(new Object[]{
                p.getId(),
                p.getNombre(),
                p.getTratamiento()
            });
            temp = temp.getSiguiente();
        }
    }

    private void atenderPaciente() {
        if (cola.estaVacia()) {
            JOptionPane.showMessageDialog(vista, "No hay pacientes en la cola.");
            return;
        }

        PacienteObservacion p = (PacienteObservacion) cola.desencolar();
        JOptionPane.showMessageDialog(vista,
                "Atendiendo al paciente:\n" +
                "ID: " + p.getId() + "\n" +
                "Nombre: " + p.getNombre() + "\n" +
                "Tratamiento: " + p.getTratamiento());

        mostrarCola();
    }

    private void limpiarCampos() {
        vista.JTF_FID.setText("");
        vista.JTF_FNombre.setText("");
        vista.JTF_FTratamiento.setText("");
    }
}