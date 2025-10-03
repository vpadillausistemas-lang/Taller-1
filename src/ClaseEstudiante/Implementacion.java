package ClaseEstudiante;

public class Implementacion {
    public static void main(String[] args) {
        System.out.println("  EJERCICIO 1: CLASE ESTUDIANTE   ");

        // CREAR ESTUDIANTES
        System.out.println(">>> Creando estudiantes...\n");

        Estudiante estudiante1 = new Estudiante(
                "Geto",
                20,
                "Ingeniería de Sistemas",
                4.2
        );

        Estudiante estudiante2 = new Estudiante(
                "Satoru",
                19,
                "Administración de Empresas",
                2.8
        );

        Estudiante estudiante3 = new Estudiante(
                "Megumi",
                21,
                "Contaduría Pública",
                3.5
        );

        //Método mostrarInformacion() que imprime los datos del estudiante

        System.out.println(">>> Información de los estudiantes:\n");
        estudiante1.mostrarInformacion();
        estudiante2.mostrarInformacion();
        estudiante3.mostrarInformacion();

        //Probar setters
        System.out.println(">>> María mejoró su promedio! Modificando datos...\n");
        estudiante2.setPromedio(3.2);
        estudiante2.mostrarInformacion();

        System.out.println("     RESUMEN DE ESTUDIANTES   ");
        System.out.println("Total de estudiantes creados: 3 ");

        int aprobados = 0;
        if (estudiante1.esAprobado()) aprobados++;
        if (estudiante2.esAprobado()) aprobados++;
        if (estudiante3.esAprobado()) aprobados++;

        System.out.println("Estudiantes aprobados: " + aprobados);
        System.out.println("Estudiantes reprobados: " + (3 - aprobados));

        // Calcular promedio general
        double promedioGeneral = (estudiante1.getPromedio() +
                estudiante2.getPromedio() +
                estudiante3.getPromedio()) / 3.0;
        System.out.println("Promedio general del grupo: " +
                String.format("%.2f", promedioGeneral));


    }

}
