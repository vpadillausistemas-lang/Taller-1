package FigurasClase;
import java.util.ArrayList;
public class Implementacion {
        public static void main(String[] args) {
            ArrayList<Figura> figuras = new ArrayList<>();

            figuras.add(new Circulo(5));
            figuras.add(new Rectangulo(4, 6));
            figuras.add(new Triangulo(3, 4, 3, 4, 5));

            double areaTotal = 0;
            for (Figura f : figuras) {
                // Muestra el tipo de figura
                System.out.println("Figura: " + f.getClass().getSimpleName());

                System.out.println("Área: " + f.calcularArea());
                System.out.println("Perímetro: " + f.calcularPerimetro());
                System.out.println("-------------------");

                areaTotal += f.calcularArea();
            }

            System.out.println("Área total de todas las figuras: " + areaTotal);
        }
    }