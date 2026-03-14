
package Controlador;
import Modelo.*;
import Vista.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
public class ControladorCajon implements ActionListener{
    private Pila pila;
    private Vista_Principal vista;
    
    public ControladorCajon(Pila pila, Vista_Principal vista) {
        this.pila = pila;
        this.vista = vista;
        
        vista.JB_CAgregar.addActionListener(this);
        vista.JB_CMostrar.addActionListener(this);
        vista.JB_CSACAR.addActionListener(this);
    }
     @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == vista.JB_CAgregar) {
            agregarMedicamento();
        } else if (src == vista.JB_CMostrar) {
            mostrarPila();
        } else if (src == vista.JB_CSACAR) {
            sacarMedicamento();
        }
    }
    private void agregarMedicamento() {
        String nombre = vista.JTF_CNombre.getText().trim();
    String tipo = vista.JTF_CTipo.getText().trim();
    String cantidadTexto = vista.JTF_CCantidad.getText().trim();

    if (nombre.isEmpty() || tipo.isEmpty() || cantidadTexto.isEmpty()) {
        JOptionPane.showMessageDialog(vista, "Por favor llena todos los campos.");
        return;
    }

    try {
        int cantidad = Integer.parseInt(cantidadTexto);

        Medicina m = new Medicina(nombre, tipo, cantidad); 
        pila.agregar(m);

        limpiarCampos();
        JOptionPane.showMessageDialog(vista, "Medicamento agregado al cajón.");
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(vista, "La cantidad debe ser un número entero.");
    }
    }
    private void mostrarPila() {
        DefaultTableModel modelo = (DefaultTableModel) vista.JTB_Cajon.getModel();
        modelo.setRowCount(0); 

        Nodo temp = pila.getCabeza();
        while (temp != null) {
            Medicina m = (Medicina) temp.getDato();
            modelo.addRow(new Object[]{
                m.getNombre(),
                m.getTipo(),
                m.getCantidad()
            });
            temp = temp.getSiguiente();
        }
    }
    private void sacarMedicamento() {
        if (pila.estaVacia()) {
            JOptionPane.showMessageDialog(vista, "No hay Medicamentos apilados.");
            return;
        }
        Medicina m = (Medicina) pila.eliminar();
        JOptionPane.showMessageDialog(vista,
                "sacando el medicamento:\n" +
                "Nombre: " + m.getNombre()+ "\n" +
                "Tipo: " + m.getTipo()+ "\n" +
                "Cantidad: " + m.getCantidad());

        mostrarPila(); 
    }
    private void limpiarCampos() {
        vista.JTF_CNombre.setText("");
        vista.JTF_CTipo.setText("");
        vista.JTF_CCantidad.setText("");
    }
}
