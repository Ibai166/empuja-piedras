package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    public static Nivel generarNivel(int n) {

        if (n < 0 || n >= getTotalNiveles()) {
            throw new IndexOutOfBoundsException(
                    "No existe ese nivel.");
        }

        int idxDesde = 0;
        int idxHasta;

        for (int i = 0; i < n; i++) {
            idxDesde = Const.NIVELES.indexOf("---", idxDesde) + 4;
        }

        idxHasta = Const.NIVELES.indexOf("---", idxDesde);

        if (idxHasta == -1) {
            idxHasta = Const.NIVELES.length();
        }

        String txtBloque = Const.NIVELES.substring(idxDesde, idxHasta);

        int idxSalto = txtBloque.indexOf('\n');

        String titulo = txtBloque.substring(0, idxSalto);
        String txtNivel = txtBloque.substring(idxSalto + 1);

        return new Nivel(titulo, txtNivel, n);
    }

    public static int getTotalNiveles() {
        int numeroNiveles = 0;

        if (Const.NIVELES.isBlank()) {
            return 0;
        }

        int idxSeparador = Const.NIVELES.indexOf("---");

        if (idxSeparador == -1) {
            return 1;
        }

        numeroNiveles = 1;

        while (idxSeparador != -1) {
            idxSeparador = Const.NIVELES.indexOf("---", idxSeparador + 3);
            numeroNiveles++;
        }

        return numeroNiveles;
    }
}
