package SistemaDeEmpleados;

class EmpleadoComision extends Empleado {
    private double ventasRealizadas;
    private double porcentajeComision;

    public EmpleadoComision(String nombre, String identificacion, double salarioBase, double ventasRealizadas, double porcentajeComision) {
        super(nombre, identificacion, salarioBase);
        this.ventasRealizadas = ventasRealizadas;
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (ventasRealizadas * porcentajeComision);
    }
}