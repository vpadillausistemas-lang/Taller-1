package SistemaDeEmpleados;

 abstract class Empleado {

     protected String nombre;
     protected String identificacion;
     protected double salarioBase;

     public Empleado(String nombre, String identificacion, double salarioBase) {
         this.nombre = nombre;
         this.identificacion = identificacion;
         this.salarioBase = salarioBase;
     }

     // Método abstracto
     public abstract double calcularSalario();

     // Método común
     public void mostrarInformacion() {
         System.out.println("Nombre: " + nombre);
         System.out.println("Identificación: " + identificacion);
         System.out.println("Salario: " + calcularSalario());
     }
 }







