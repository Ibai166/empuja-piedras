package edu.masanz.da.ut4.app;

import edu.masanz.da.ut4.modelo.Nivel;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class MainConsola {

    public static void main(String[] args) {
        GUI.mostrarTitulo();

        Nivel nivel = Util.generarNivel(1);

        GUI.mostrarMenu();

        nivel.mostrarMapa();

        while (!nivel.estaTerminada()) {

            String accion = GUI.pedirAccion();

            if ("0".equals(accion)) {
                break;
            }

            nivel.gestionarAccion(accion);

            nivel.mostrarMapa();
        }
    }
}
