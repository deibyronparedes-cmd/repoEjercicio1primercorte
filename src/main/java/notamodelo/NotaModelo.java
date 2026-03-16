package NotaModelo;

public class NotaModelo {

    private double nota;

    // Setter
    public void setNota(double nota) {
        this.nota = nota;
    }

    // Lógica para clasificar la nota
    public String obtenerClasificacion() {

        if (nota < 0 || nota > 10) {
            return "Nota inválida";
        } else if (nota >= 9) {
            return "Excelente";
        } else if (nota >= 7) {
            return "Bueno";
        } else if (nota >= 6) {
            return "Aceptable";
        } else {
            return "Reprobado";
        }
    }
}
