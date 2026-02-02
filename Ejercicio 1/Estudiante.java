public class Estudiante {

    private String codigo;
    private String nombre;
    private double[] calificaciones;

    public Estudiante(String codigo, String nombre, double[] calificaciones) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.calificaciones = calificaciones;
    }

    public double calcularPromedio() {
        double suma = 0;
        for (double nota : calificaciones) {
            suma += nota;
        }
        return suma / calificaciones.length;
    }

    public double obtenerMaxima() {
        double max = calificaciones[0];
        for (double nota : calificaciones) {
            if (nota > max) {
                max = nota;
            }
        }
        return max;
    }

    public double obtenerMinima() {
        double min = calificaciones[0];
        for (double nota : calificaciones) {
            if (nota < min) {
                min = nota;
            }
        }
        return min;
    }

    public boolean aprobo() {
        return calcularPromedio() >= 3.0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }
}
