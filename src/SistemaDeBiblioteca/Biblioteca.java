package SistemaDeBiblioteca;
import java.util.ArrayList;


public class Biblioteca {
    // Atributos privados
    private String nombre;
    private ArrayList<Libro> libros;


    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }

    // ========== GETTERS Y SETTERS ==========

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // ========== MÉTODOS DE GESTIÓN ==========

    public void agregarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("✓ Libro agregado: \"" + libro.getTitulo() + "\"");
    }


    public void prestarLibro(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                if (libro.isDisponible()) {
                    libro.setDisponible(false);
                    System.out.println("✓ Libro prestado exitosamente");
                    System.out.println("  Título: " + libro.getTitulo());
                    System.out.println("  Autor: " + libro.getAutor());
                    System.out.println("  ⚠ Recuerda devolverlo a tiempo");
                } else {
                    System.out.println("✗ El libro \"" + libro.getTitulo() + "\" no está disponible");
                    System.out.println("  Actualmente está prestado");
                }
                System.out.println();
                return;
            }
        }
        System.out.println("✗ No se encontró ningún libro con ISBN: " + isbn);
        System.out.println();
    }


    public void devolverLibro(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                if (!libro.isDisponible()) {
                    libro.setDisponible(true);
                    System.out.println("✓ Libro devuelto exitosamente");
                    System.out.println("  Título: " + libro.getTitulo());
                    System.out.println("  ¡Gracias por devolverlo!");
                } else {
                    System.out.println("⚠ Este libro no estaba prestado");
                    System.out.println("  Título: " + libro.getTitulo());
                }
                System.out.println();
                return;
            }
        }
        System.out.println("✗ No se encontró ningún libro con ISBN: " + isbn);
        System.out.println();
    }


    public Libro buscarLibro(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                return libro;
            }
        }
        return null;
    }


    public void listarLibrosDisponibles() {
        System.out.println("        LIBROS DISPONIBLES EN " + nombre.toUpperCase());
        System.out.println();

        boolean hayDisponibles = false;
        int contador = 1;

        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                System.out.println(contador + ".");
                libro.mostrarInformacion();
                hayDisponibles = true;
                contador++;
            }
        }

        if (!hayDisponibles) {
            System.out.println("  ⚠ No hay libros disponibles en este momento");
            System.out.println();
        }
    }

    /**
     * Lista todos los libros de la biblioteca (disponibles y prestados)
     */
    public void listarTodosLosLibros() {
        System.out.println("         CATÁLOGO COMPLETO DE " + nombre.toUpperCase());
        System.out.println("  Total de libros: " + libros.size());
        System.out.println();

        for (int i = 0; i < libros.size(); i++) {
            System.out.println((i + 1) + ".");
            libros.get(i).mostrarInformacion();
        }
    }

    /**
     * Obtiene estadísticas de la biblioteca
     */
    public void mostrarEstadisticas() {
        int disponibles = 0;
        int prestados = 0;

        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                disponibles++;
            } else {
                prestados++;
            }
        }

        System.out.println("             ESTADÍSTICAS DE LA BIBLIOTECA            ");
        System.out.println("Total de libros: " + libros.size());
        System.out.println("Libros disponibles: " + disponibles);
        System.out.println(" Libros prestados: " + prestados);
        System.out.println(" Porcentaje de ocupación: " +
                String.format("%.1f", (prestados * 100.0 / libros.size())) + "%");
        System.out.println();
    }

}