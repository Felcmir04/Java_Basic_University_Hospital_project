
package Controlador;
import Modelo.*;
import Vista.Vista_Principal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
 
public class ControladorMedicos implements ActionListener {
    private ListaCircular lista;
    private Vista_Principal vista;
    private Nodo medicoActual;

    public ControladorMedicos(ListaCircular lista, Vista_Principal vista) {
        this.lista = lista;
        this.vista = vista;

        this.vista.JB_MAgregar.addActionListener(this);
        this.vista.JB_MSiguiente.addActionListener(this);
        this.vista.JB_MEliminar.addActionListener(this);
        this.vista.JB_MMostrar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.JB_MAgregar) {
            agregarMedico();
        } else if (e.getSource() == vista.JB_MSiguiente) {
            siguienteMedico();
        } else if (e.getSource() == vista.JB_MEliminar) {
            eliminarActual();
        } else if (e.getSource() == vista.JB_MMostrar) {
            mostrarMedico(medicoActual);
        }
    }

    private void agregarMedico() {
        String id = vista.JTF_MID.getText().trim();
        String nombre = vista.JTF_MNombre.getText().trim();
        String especialidad = vista.JTF_MEspecialidad.getText().trim();
        String turno = vista.JCB_MTurno.getSelectedItem().toString();

        if (id.isEmpty() || nombre.isEmpty() || especialidad.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Complete todos los campos.");
            return;
        }

        Medico m = new Medico(id, nombre, especialidad, turno);
        lista.agregar(m);

        if (medicoActual == null) {
            medicoActual = lista.getCabeza();
        }

        JOptionPane.showMessageDialog(vista, "Medico agregado correctamente.");
        limpiarCampos();
    }
    private void siguienteMedico() {
        if (medicoActual != null) {
            medicoActual = medicoActual.getSiguiente();
            mostrarMedico(medicoActual);
        } else {
            JOptionPane.showMessageDialog(vista, "No hay medicos en la lista.");
        }
    }
    private void eliminarActual() {
        if (medicoActual == null) {
            JOptionPane.showMessageDialog(vista, "No hay medicos para eliminar.");
            return;
        }

        String id = ((Medico) medicoActual.getDato()).getId();
        lista.eliminar(id);

        medicoActual = lista.getCabeza();
        JOptionPane.showMessageDialog(vista, "Medico eliminado correctamente.");
    }
    private void mostrarMedico(Nodo nodo) {
        if (nodo != null) {
            vista.JTA_Medicos.setText(nodo.getDato().toString());
        } else {
            vista.JTA_Medicos.setText("No hay medicos en turno");
        }
    }

    private void mostrarTodos() {
        if (lista.getCabeza() == null) {
            vista.JTA_Medicos.setText("No hay medicos registrados.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        Nodo aux = lista.getCabeza();
        do {
            Medico m = (Medico) aux.getDato();
            sb.append(m.toString()).append("\n---------------------\n");
            aux = aux.getSiguiente();
        } while (aux != lista.getCabeza());

        vista.JTA_Medicos.setText(sb.toString());
        JOptionPane.showMessageDialog(vista, "Lista de medicos mostrada.");
    }

    private void limpiarCampos() {
        vista.JTF_MID.setText("");
        vista.JTF_MNombre.setText("");
        vista.JTF_MEspecialidad.setText("");
        vista.JCB_MTurno.setSelectedIndex(0);
    }
}