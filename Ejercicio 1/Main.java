public class Main {

    public static void main(String[] args) {

        GestorCurso curso = new GestorCurso(5);

        curso.agregarEstudiante(new Estudiante(
                "1", "Estudiante 1",
                new double[]{4.5, 3.8, 4.2, 4.0}));

        curso.agregarEstudiante(new Estudiante(
                "2", "Estudiante 2",
                new double[]{2.5, 2.8, 3.0, 2.9}));

        curso.agregarEstudiante(new Estudiante(
                "3", "Estudiante 3",
                new double[]{3.5, 3.7, 3.9, 3.6}));

        curso.agregarEstudiante(new Estudiante(
                "4", "Estudiante 4",
                new double[]{4.8, 4.9, 5.0, 4.7}));

        curso.agregarEstudiante(new Estudiante(
                "5", "Estudiante 5",
                new double[]{1.5, 2.0, 2.3, 1.8}));

        curso.mostrarListado();

        System.out.println("PROMEDIO GENERAL DEL CURSO: " + curso.promedioGeneral());
        System.out.println("MEJOR ESTUDIANTE: " + curso.mejorEstudiante().getNombre());

        curso.estadisticasAprobacion();
        curso.distribucionCalificaciones();
    }
}
