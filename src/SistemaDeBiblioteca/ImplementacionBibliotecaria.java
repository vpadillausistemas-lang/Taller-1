
package SistemaDeBiblioteca;
public class ImplementacionBibliotecaria {
    public static void main(String[] args) {
        System.out.println("       EJERCICIO 3: SISTEMA DE BIBLIOTECA            ");
        System.out.println();

        // ========== CREAR BIBLIOTECA ==========
        System.out.println(">>> CREACIÓN DE LA BIBLIOTECA <<<");
        System.out.println();

        Biblioteca biblioteca = new Biblioteca("Biblioteca Central Roldanillo");
        System.out.println(" Biblioteca creada: " + biblioteca.getNombre());
        System.out.println();

        // ========== CREAR LIBROS ==========
        System.out.println(">>> CREACIÓN DE LIBROS <<<");
        System.out.println();

        Libro libro1 = new Libro(
                "Cien Años de Soledad",
                "Gabriel García Márquez",
                "978-3-16-148410-0"
        );

        Libro libro2 = new Libro(
                "Don Quijote de la Mancha",
                "Miguel de Cervantes",
                "978-0-14-043723-0"
        );

        Libro libro3 = new Libro(
                "1984",
                "George Orwell",
                "978-0-452-28423-4"
        );

        Libro libro4 = new Libro(
                "El Principito",
                "Antoine de Saint-Exupéry",
                "978-0-15-601219-0"
        );

        Libro libro5 = new Libro(
                "Crónica de una Muerte Anunciada",
                "Gabriel García Márquez",
                "978-0-307-38743-4"
        );

        // ========== AGREGAR LIBROS A LA BIBLIOTECA ==========
        System.out.println(">>> AGREGANDO LIBROS A LA BIBLIOTECA <<<");
        System.out.println();

        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);
        biblioteca.agregarLibro(libro4);
        biblioteca.agregarLibro(libro5);
        System.out.println();

        // ========== LISTAR TODOS LOS LIBROS ==========
        biblioteca.listarTodosLosLibros();
        System.out.println();

        // ========== PRÉSTAMOS DE LIBROS ==========
        System.out.println("  OPERACIONES DE PRÉSTAMO");
        System.out.println();

        System.out.println("→ Préstamo 1: Cien Años de Soledad");
        biblioteca.prestarLibro("978-3-16-148410-0");

        System.out.println("→ Préstamo 2: 1984");
        biblioteca.prestarLibro("978-0-452-28423-4");

        System.out.println("→ Préstamo 3: El Principito");
        biblioteca.prestarLibro("978-0-15-601219-0");

        System.out.println("→ Intento de préstamo de libro ya prestado:");
        biblioteca.prestarLibro("978-3-16-148410-0"); // Ya prestado

        System.out.println("→ Intento de préstamo con ISBN inexistente:");
        biblioteca.prestarLibro("978-9-99-999999-9");

        // ========== LISTAR LIBROS DISPONIBLES ==========
        biblioteca.listarLibrosDisponibles();
        System.out.println();

        // ========== BÚSQUEDA DE LIBROS ==========
        System.out.println("  BÚSQUEDA DE LIBROS");
        System.out.println();

        System.out.println("→ Buscando 'Don Quijote de la Mancha':");
        Libro encontrado = biblioteca.buscarLibro("Don Quijote de la Mancha");
        if (encontrado != null) {
            System.out.println("✓ Libro encontrado:");
            encontrado.mostrarInformacion();
        } else {
            System.out.println("✗ Libro no encontrado");
        }
        System.out.println();

        System.out.println("→ Buscando libro inexistente:");
        Libro noEncontrado = biblioteca.buscarLibro("Harry Potter");
        if (noEncontrado != null) {
            System.out.println("✓ Libro encontrado:");
            noEncontrado.mostrarInformacion();
        } else {
            System.out.println("✗ Libro no encontrado en la biblioteca");
        }
        System.out.println();

        // ========== DEVOLUCIONES ==========
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("  OPERACIONES DE DEVOLUCIÓN");
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println();

        System.out.println("→ Devolución 1: Cien Años de Soledad");
        biblioteca.devolverLibro("978-3-16-148410-0");

        System.out.println("→ Devolución 2: 1984");
        biblioteca.devolverLibro("978-0-452-28423-4");

        System.out.println("→ Intento de devolver libro no prestado:");
        biblioteca.devolverLibro("978-0-14-043723-0"); // Don Quijote (nunca fue prestado)

        // ========== ESTADO ACTUALIZADO ==========
        biblioteca.listarLibrosDisponibles();
        System.out.println();

        // ========== ESTADÍSTICAS FINALES ==========
        biblioteca.mostrarEstadisticas();


        System.out.println("                  FIN DE LA PRUEBA                     ");
        System.out.println("          Sistema de Biblioteca Funcionando           ");
    }
}