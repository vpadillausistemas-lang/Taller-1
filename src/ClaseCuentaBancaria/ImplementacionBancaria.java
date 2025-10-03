package ClaseCuentaBancaria;

public class ImplementacionBancaria {
        public static void main(String[] args) {
            System.out.println(" CUENTA BANCARIA   ");

            // CREAR CUENTAS

            CuentaBancaria cuenta1 = new CuentaBancaria("001-2345-678", " Yuji");
            CuentaBancaria cuenta2 = new CuentaBancaria("001-6789-012", "Itadori ");

            System.out.println("✓ Cuenta de Yuji creada");
            System.out.println("✓ Cuenta de Itadori creada");
            System.out.println();

            // OPERACIONES CON CUENTA 1
            System.out.println(" MOVIMIENTOS CON CUENTA DE YUJI");


            System.out.println(" Depósito inicial:");
            cuenta1.depositar(5000.00);

            System.out.println("Retiro de $2000:");
            cuenta1.retirar(2000.00);

            System.out.println("→ Intento de retiro de $4000 (sin saldo suficiente):");
            cuenta1.retirar(4000.00);

            System.out.println("→ Intento de depósito inválido:");
            cuenta1.depositar(-500.00);

            // OPERACIONES CON CUENTA 2
            System.out.println("  OPERACIONES CON CUENTA DE ITADORI");

            System.out.println("→ Depósito inicial:");
            cuenta2.depositar(3000.00);

            System.out.println("→ Segundo depósito:");
            cuenta2.depositar(1500.00);

            System.out.println("  TRANSFERENCIA ENTRE CUENTAS");

            System.out.println(" Yuji transfiere $1500 a Itadori:");
            cuenta1.transferir(cuenta2, 1500.00);

            System.out.println("Itadori intenta transferir $6000 a Yuji (sin saldo suficiente):");
            cuenta2.transferir(cuenta1, 6000.00);

            System.out.println("  ESTADO FINAL DE LAS CUENTAS");


            cuenta1.mostrarInformacion();
            cuenta2.mostrarInformacion();

            System.out.println("  CONSULTA DE SALDOS");

            System.out.println("Saldo de " + cuenta1.getTitular() + ": $" +
                    String.format("%.2f", cuenta1.consultarSaldo()));
            System.out.println("Saldo de " + cuenta2.getTitular() + ": $" +
                    String.format("%.2f", cuenta2.consultarSaldo()));
            System.out.println();

            // ========== RESUMEN FINAL ==========
            double totalDinero = cuenta1.consultarSaldo() + cuenta2.consultarSaldo();

            System.out.println("║           RESUMEN DEL BANCO               ║");
            System.out.println(" Total de cuentas: 2 ");
            System.out.println("Total de dinero en el banco: ");
            System.out.println(" $" + String.format("%.2f", totalDinero) + "  ");
        }
}
