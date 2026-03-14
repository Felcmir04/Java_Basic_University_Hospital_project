
package Controlador;
import Modelo.ListaSimple;
import Modelo.Nodo;
import Modelo.Paciente;
import Vista.Vista_Principal;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import javax.swing.JOptionPane;

public class ControladorPacientes implements ActionListener {
    private ListaSimple listasimple;
    private Vista_Principal vista;

    public ControladorPacientes(ListaSimple listasimple, Vista_Principal vista) {
        this.vista = vista;
        this.listasimple = listasimple;

        this.vista.JB_PAgregar.addActionListener(this);
        this.vista.JB_PEliminar.addActionListener(this);
        this.vista.JB_PMostrar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.JB_PAgregar) {
            agregarPaciente();
        } else if (e.getSource() == vista.JB_PEliminar) {
            eliminarPaciente();
        } else if (e.getSource() == vista.JB_PMostrar) {
            actualizarTabla(); 
        }
    }

    private void agregarPaciente() {
        
        if (vista.JTF_PID.getText().trim().isEmpty() ||
            vista.JTF_PNombre.getText().trim().isEmpty() ||
            vista.JTF_PEdad.getText().trim().isEmpty() ||
            vista.JTF_PGenero.getText().trim().isEmpty() ||
            vista.JTF_PMotivo.getText().trim().isEmpty() ||
            vista.JTF_PFechaIngreso.getText().trim().isEmpty() ||
            vista.JTF_PHoraIngreso.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(null, "Debes llenar todos los campos antes de agregar el paciente.");
            return;
        }

        
        int edad;
        try {
            edad = Integer.parseInt(vista.JTF_PEdad.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "La edad debe ser un numero valido.");
            return;
        }

        
        Paciente p = new Paciente(
            vista.JTF_PID.getText().trim(),
            vista.JTF_PNombre.getText().trim(),
            edad,
            vista.JTF_PGenero.getText().trim(),
            vista.JTF_PMotivo.getText().trim(),
            vista.JTF_PFechaIngreso.getText().trim(),
            vista.JTF_PHoraIngreso.getText().trim(),
            vista.JCB_PPrioridad.getSelectedItem().toString()
        );

       
        listasimple.agregar(p);
        JOptionPane.showMessageDialog(null, "Paciente agregado correctamente.");
        limpiarCampos();
    }

    private void eliminarPaciente() {
        String id = vista.JTF_PIDEliminar.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(null, " Ingrese el ID del paciente a eliminar.");
            return;
        }

        boolean eliminado = listasimple.eliminar(id);

        if (eliminado) {
            JOptionPane.showMessageDialog(null, "Paciente eliminado correctamente.");
           
        } else {
            JOptionPane.showMessageDialog(null, "No se encontró ningun paciente con ese ID.");
        }
    }

    private void actualizarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) vista.JTB_Pacientes.getModel();
        modelo.setRowCount(0);

        Nodo aux = listasimple.getCabeza();
        while (aux != null) {
            Paciente p = (Paciente) aux.getDato();
            modelo.addRow(new Object[]{
                p.getId(),
                p.getNombre(),
                p.getEdad(),
                p.getGenero(),
                p.getMotivo(),
                p.getFechaIngreso(),
                p.getHoraIngreso(),
                p.getPrioridad()
            });
            aux = aux.getSiguiente();
        }

        JOptionPane.showMessageDialog(null, "Lista de pacientes actualizada.");
    }

    private void limpiarCampos() {
        vista.JTF_PID.setText("");
        vista.JTF_PNombre.setText("");
        vista.JTF_PEdad.setText("");
        vista.JTF_PGenero.setText("");
        vista.JTF_PMotivo.setText("");
        vista.JTF_PFechaIngreso.setText("");
        vista.JTF_PHoraIngreso.setText("");
        vista.JCB_PPrioridad.setSelectedIndex(0);
    }
    
} 
   

