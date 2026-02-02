public class GestorCurso {

    private Estudiante[] estudiantes;
    private int cantidad;

    public GestorCurso(int tamaño) {
        estudiantes = new Estudiante[tamaño];
        cantidad = 0;
    }

    public void agregarEstudiante(Estudiante e) {
        if (cantidad < estudiantes.length) {
            estudiantes[cantidad] = e;
            cantidad++;
        } else {
            System.out.println("No se pueden agregar más estudiantes.");
        }
    }

    public void mostrarListado() {
        System.out.println("LISTADO DE ESTUDIANTES");
        for (int i = 0; i < cantidad; i++) {
            System.out.println(
                estudiantes[i].getNombre() +
                " | Promedio: " +
                estudiantes[i].calcularPromedio()
            );
        }
        System.out.println();
    }

    public double promedioGeneral() {
        double suma = 0;
        for (int i = 0; i < cantidad; i++) {
            suma += estudiantes[i].calcularPromedio();
        }
        return suma / cantidad;
    }

    public Estudiante mejorEstudiante() {
        Estudiante mejor = estudiantes[0];
        for (int i = 1; i < cantidad; i++) {
            if (estudiantes[i].calcularPromedio() > mejor.calcularPromedio()) {
                mejor = estudiantes[i];
            }
        }
        return mejor;
    }

    public void estadisticasAprobacion() {
        int aprobados = 0;
        int reprobados = 0;

        for (int i = 0; i < cantidad; i++) {
            if (estudiantes[i].aprobo()) {
                aprobados++;
            } else {
                reprobados++;
            }
        }

        System.out.println("APROBADOS: " + aprobados);
        System.out.println("REPROBADOS: " + reprobados);
        System.out.println("PORCENTAJE APROBADOS: " + (aprobados * 100.0 / cantidad) + "%");
    }

    public void distribucionCalificaciones() {
        int excelente = 0, bueno = 0, aceptable = 0, insuficiente = 0;

        for (int i = 0; i < cantidad; i++) {
            double promedio = estudiantes[i].calcularPromedio();

            if (promedio >= 4.5) excelente++;
            else if (promedio >= 3.5) bueno++;
            else if (promedio >= 3.0) aceptable++;
            else insuficiente++;
        }

        System.out.println("\nDISTRIBUCIÓN DE CALIFICACIONES");
        System.out.println("Excelente: " + excelente);
        System.out.println("Bueno: " + bueno);
        System.out.println("Aceptable: " + aceptable);
        System.out.println("Insuficiente: " + insuficiente);
    }
}
