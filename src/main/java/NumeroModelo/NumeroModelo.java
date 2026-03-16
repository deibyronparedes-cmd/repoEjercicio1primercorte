package Modelo;

public class NumeroModelo {

    private int n1;
    private int n2;
    private int n3;

    public void setNumeros(int n1, int n2, int n3) {
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
    }

    public int obtenerMayor() {
        int mayor = n1;

        if (n2 > mayor) {
            mayor = n2;
        }
        if (n3 > mayor) {
            mayor = n3;
        }

        return mayor;
    }

    public String obtenerRepetido() {
        if (n1 == n2 && n1 == n3) {
            return "Todos los números son iguales: " + n1;
        } else if (n1 == n2) {
            return "El número repetido es: " + n1;
        } else if (n1 == n3) {
            return "El número repetido es: " + n1;
        } else if (n2 == n3) {
            return "El número repetido es: " + n2;
        } else {
            return "No hay números repetidos";
        }
    }
}
