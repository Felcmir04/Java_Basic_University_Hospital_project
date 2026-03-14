
package proyectohospital;
import Modelo.*;
import Vista.*;
import Controlador.*;

public class ProyectoHospital {

    
    public static void main(String[] args) {
        Vista_Principal vp = new Vista_Principal();
        ListaSimple ls = new ListaSimple();
        ListaCircular lc = new ListaCircular();
        ListaDoble ld = new ListaDoble();
        ListaCircularDoble lcd = new ListaCircularDoble();
        Cola c = new Cola();
        Pila p = new Pila();
        ControladorMedicos cm = new ControladorMedicos(lc, vp);
        ControladorPacientes cp = new ControladorPacientes(ls, vp);
        ControladorObservacion co = new ControladorObservacion(ld, vp);
        ControladorRotacion cr = new ControladorRotacion(lcd, vp);
        ControladorFarmacia cf = new ControladorFarmacia(c, vp);
        ControladorCajon cc = new ControladorCajon(p, vp);
        vp.setVisible(true);
       
    }
    
}
