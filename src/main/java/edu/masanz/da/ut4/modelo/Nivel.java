package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {

    private String titulo;
    private int numNivel;
    private String nivelInicial;
    private String nivelActual;
    private Personaje personaje;

    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.nivelInicial = nivel;
        this.nivelActual = nivel;
        this.numNivel = numNivel;
        this.personaje = buscarPersonaje();


        if (this.personaje == null){
            throw new RuntimeException("No se encontró el personaje 'J' en el nivel.");
        }
    }

    public Personaje buscarPersonaje() {
        int fila = 0;
        int columna = 0;

        for (int i = 0; i < nivelActual.length(); i++) {
            char c = nivelActual.charAt(i);

            if (c == Const.JUGADOR.charAt(0)){
                return new Personaje(fila, columna);
            } else if (c == '\n'){
                fila++;
                columna = 0;
            } else if (c != '\r') {
                columna++;
            }
        }
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {
        if (!contiene(fila, columna)) {
            return null;
        }

        int indice = fila * (getColumnas() + 1) + columna;

        return nivelActual.substring(indice, indice + 1);
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
        if (!contiene(fila, columna)) {
            return;
        }

        int indice = fila * (getColumnas() + 1) + columna;

        nivelActual = nivelActual.substring(0, indice)
                + casilla
                + nivelActual.substring(indice + 1);
    }

    public boolean contiene(int fila, int columna) {
        return fila >= 0 && fila < getFilas()
                && columna >= 0 && columna < getColumnas();
    }

    public int getFilas() {
        return nivelActual.length() / (getColumnas() +1);
    }

    public int getColumnas() {
        return nivelActual.indexOf('\n');
    }

    public boolean estaTerminada() {
        return !nivelActual.contains(Const.PIEDRA);
    }

    public boolean mover(String accion) {
        if (accion == null || estaTerminada()) {
            return false;
        }

        int incrementoFila = 0;
        int incrementoColumna = 0;

        switch (accion) {
            case "W":
                incrementoFila = -1;
                break;

            case "A":
                incrementoColumna = -1;
                break;

            case "S":
                incrementoFila = 1;
                break;

            case "D":
                incrementoColumna = 1;
                break;

            default:
                return false;
        }

        int fila = personaje.getFila();
        int columna = personaje.getColumna();

        int nuevaFila = fila + incrementoFila;
        int nuevaColumna = columna + incrementoColumna;

        if (!contiene(nuevaFila, nuevaColumna)) {
            return false;
        }

        String casilla = obtenerCasilla(nuevaFila, nuevaColumna);

        if (Const.PIEDRA.equals(casilla)) {

            int filaPiedra = nuevaFila + incrementoFila;
            int columnaPiedra = nuevaColumna + incrementoColumna;

            if (!contiene(filaPiedra, columnaPiedra)) {
                return false;
            }

            String siguienteCasilla =
                    obtenerCasilla(filaPiedra, columnaPiedra);

            if (Const.LIBRE.equals(siguienteCasilla)) {

                modificarCasilla(filaPiedra, columnaPiedra,
                        Const.PIEDRA);

            } else if (Const.DESTINO.equals(siguienteCasilla)) {

                modificarCasilla(filaPiedra, columnaPiedra,
                        Const.COLOCADA);

            } else {
                return false;
            }

        } else if (!Const.LIBRE.equals(casilla)) {
            return false;
        }

        modificarCasilla(fila, columna, Const.LIBRE);

        modificarCasilla(nuevaFila, nuevaColumna, Const.JUGADOR);

        personaje.setFila(nuevaFila);
        personaje.setColumna(nuevaColumna);

        return true;
    }

    public void mostrarMapa() {
        GUI.nuevaLinea();

        for (int fila = 0; fila < getFilas(); fila++) {

            for (int columna = 0; columna < getColumnas(); columna++) {

                GUI.mostrarCasilla(obtenerCasilla(fila, columna));
            }

            GUI.nuevaLinea();
        }
    }

    public void gestionarAccion(String accion) {
        if ("0".equals(accion)) {
            return;
        }

        if ("W".equals(accion) || "A".equals(accion)
                || "S".equals(accion) || "D".equals(accion)) {

            if (mover(accion)) {

                GUI.mostrarMensaje(
                        "Te has desplazado a la fila "
                                + personaje.getFila()
                                + ", columna "
                                + personaje.getColumna() + ".");
            }

        } else {
            GUI.mostrarMensaje("Acción desconocida.");
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
        nivelActual = nivelInicial;
        personaje = buscarPersonaje();
    }

    public void siguienteNivel() {
        Nivel siguiente = Util.generarNivel(numNivel + 1);

        this.titulo = siguiente.titulo;
        this.numNivel = siguiente.numNivel;
        this.nivelInicial = siguiente.nivelInicial;
        this.nivelActual = siguiente.nivelActual;
        this.personaje = siguiente.personaje;
    }

    public int getNumNivel() {
        return numNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}
