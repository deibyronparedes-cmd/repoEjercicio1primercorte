
   package Vista;

import java.util.Scanner;

public class Vista {

    private final Scanner leer;

    public Vista() {
        leer = new Scanner(System.in);
    }

    public int capturarNumero() {
        System.out.print("Ingrese un número: ");
        return leer.nextInt();
    }

    public void mostrarMayor(int mayor) {
        System.out.println("El número mayor es: " + mayor);
    }

    public double capturarNota() {
        System.out.print("Ingrese la nota (0 a 10): ");
        return leer.nextDouble();
    }

    public void mostrarResultadoNota(String resultado) {
        System.out.println("Clasificación de la nota: " + resultado);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
// Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
}
