package SistemaDeEmpleados;

    class EmpleadoPorHoras extends Empleado {
        private int horasTrabajadas;
        private double valorHora;

        public EmpleadoPorHoras(String nombre, String identificacion, double salarioBase, int horasTrabajadas, double valorHora) {
            super(nombre, identificacion, salarioBase);
            this.horasTrabajadas = horasTrabajadas;
            this.valorHora = valorHora;
        }

        @Override
        public double calcularSalario() {
            return horasTrabajadas * valorHora;
        }
    }

