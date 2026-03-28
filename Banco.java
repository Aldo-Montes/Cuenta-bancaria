public class Main {
    
    // Atributos de la cuenta bancaria
    String titular;
    double saldo;

    // Constructor: Se ejecuta al crear la cuenta
    public Main(String nombreTitular, double saldoInicial) {
        this.titular = nombreTitular;
        this.saldo = saldoInicial;
    }

    // Método para ingresar dinero
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad;
            System.out.println("Depositaste: $" + cantidad + " MXN");
        }
    }

    // Método para sacar dinero con validación
    public void retirar(double cantidad) {
        if (cantidad > 0 && this.saldo >= cantidad) {
            this.saldo -= cantidad;
            System.out.println("Retiraste: $" + cantidad + " MXN");
        } else {
            System.out.println("Movimiento rechazado: Fondos insuficientes para retirar $" + cantidad);
        }
    }

    // Método para ver cuánto dinero queda
    public void consultarSaldo() {
        System.out.println("Saldo actual de " + this.titular + ": $" + this.saldo + " MXN");
    }

    // Motor principal del programa
    public static void main(String[] args) {
        // 1. Creamos tu cuenta con un saldo inicial
        Main miCuenta = new Main("Aldo", 1500.0);
        
        System.out.println("--- Bienvenido a tu Banco ---");
        miCuenta.consultarSaldo();
        System.out.println("-----------------------------\n");
        
        // 2. Simulamos algunos movimientos
        miCuenta.depositar(500.0);
        miCuenta.retirar(300.0);
        
        // 3. Intentamos retirar más dinero del que hay para probar la validación
        miCuenta.retirar(5000.0); 
        
        System.out.println("\n--- Resumen Final ---");
        miCuenta.consultarSaldo();
    }
}