package SistemaDeEmpleados;
import java.util.ArrayList;

public class ImplementacionDeSistema {

        public static void main(String[] args) {
            ArrayList<Empleado> empleados = new ArrayList<>();

            empleados.add(new EmpleadoPorHoras("Sukuna", "123", 0, 40, 20000));
            empleados.add(new EmpleadoFijo("Kento ", "456", 1500000, 200000));
            empleados.add(new EmpleadoComision("Nanami", "789", 1000000, 5000000, 0.05));

            for (Empleado e : empleados) {
                e.mostrarInformacion();
                System.out.println("-------------------");
            }
        }
    }


