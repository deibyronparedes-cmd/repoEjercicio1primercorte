package Controlador;

import Modelo.NumeroModelo;     
import NotaModelo.NotaModelo;
import Vista.Vista;

public class PooElMayorDeTres {

    public static void main(String[] args) {

        Vista vista = new Vista();
        NumeroModelo modeloNumero = new NumeroModelo();

        int n1 = vista.capturarNumero();
        int n2 = vista.capturarNumero();
        int n3 = vista.capturarNumero();

        modeloNumero.setNumeros(n1, n2, n3);

        int mayor = modeloNumero.obtenerMayor();
        vista.mostrarMayor(mayor);

        // Mensaje de número repetido
        vista.mostrarMensaje(modeloNumero.obtenerRepetido());

        // ===== LÓGICA DE NOTAS =====
        NotaModelo modeloNota = new NotaModelo();

        double nota = vista.capturarNota();
        modeloNota.setNota(nota);

        String resultado = modeloNota.obtenerClasificacion();
        vista.mostrarResultadoNota(resultado);
    }
}
