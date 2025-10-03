package ClaseCuentaBancaria;

public class CuentaBancaria {
    // Atributos privados (encapsulamiento)
    private String numeroCuenta;
    private String titular;
    private double saldo;


    //Constructor
    public CuentaBancaria(String numeroCuenta, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = 0.0;  // Saldo inicial en 0
    }

    // GETTERS Y SETTERS

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }


//Metodo de operaciones bancarias
public void depositar(double monto) {
    if (monto > 0) {
        saldo += monto;
        System.out.println("✓ Depósito exitoso de $" + String.format("%.2f", monto));
        System.out.println("  Nuevo saldo: $" + String.format("%.2f", saldo));
    } else {
        System.out.println("✗ Error: El monto debe ser mayor a 0");
    }
    System.out.println();
}

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("✗ Error: El monto debe ser mayor a 0");
            System.out.println();
            return;
        }


        if (saldo >= monto) {
            saldo -= monto;
            System.out.println("✓ Retiro exitoso de $" + String.format("%.2f", monto));
            System.out.println("  Nuevo saldo: $" + String.format("%.2f", saldo));
        } else {
            System.out.println("✗ Error: Saldo insuficiente");
            System.out.println("  Saldo disponible: $" + String.format("%.2f", saldo));
            System.out.println("  Monto solicitado: $" + String.format("%.2f", monto));
        }
        System.out.println();
    }

    public double consultarSaldo() {
        return saldo;
    }
    public void transferir(CuentaBancaria destino, double monto) {
        if (monto <= 0) {
            System.out.println("✗ Error: El monto debe ser mayor a 0");
            System.out.println();
            return;
        }

        if (saldo >= monto) {
            this.saldo -= monto;
            destino.saldo += monto;
            System.out.println("✓ Transferencia exitosa de $" + String.format("%.2f", monto));
            System.out.println("  Desde: " + this.titular);
            System.out.println("  Hacia: " + destino.titular);
            System.out.println("  Tu nuevo saldo: $" + String.format("%.2f", this.saldo));
        } else {
            System.out.println("✗ Error: Saldo insuficiente para transferir");
            System.out.println("  Saldo disponible: $" + String.format("%.2f", saldo));
            System.out.println("  Monto a transferir: $" + String.format("%.2f", monto));
        }
        System.out.println();
    }


    public void mostrarInformacion() {
        System.out.println("       INFORMACIÓN DE CUENTA         ");
        System.out.println("Número: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: $" + String.format("%.2f", saldo));
        System.out.println();
    }

}
