import java.util.Scanner;

public class CuentaBancaria {
    private String titular;
    private Integer numeroCuenta;
    private Double saldo;

    public CuentaBancaria(String titular, Integer numeroCuenta, Double saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void mostrarCuenta1() {
        System.out.println("el titular es: " + this.titular);
        System.out.println(" el numero de cuenta es: " + this.numeroCuenta);
        System.out.println(" su saldo es: " + this.saldo);
    }

    public void depositar(Double cantidad) {
        if (cantidad <= 0) {
            System.out.print("La cantidad a depositar debe ser mayor que cero.");
            return;
        }
        this.saldo += cantidad;
        System.out.print("has depositado " + cantidad);
    }

    public void retirar(Double cantidad) {
        if (this.saldo >= cantidad) {
            this.saldo -= cantidad;
            System.out.print("Has retirado $ " + cantidad);
        } else {
            System.out.print("No tienes los fondos suficientes, verifica el saldo");
        }
    }

    public void transferir(Double cantidad, CuentaBancaria destino) {
        if (this.saldo >= cantidad) {
            this.saldo -= cantidad;
            destino.depositar(cantidad);
            System.out.print("Transferencia exitosa, has tranferido: " + cantidad);
        } else {
            System.out.print("fondos insuficientes, verifica el saldo");
        }

    }

     public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Ingrese el nombre del titular 1: ");
    String titular1 = scanner.nextLine();

    System.out.print("Ingrese el número de cuenta: ");
    int numeroCuenta1 = scanner.nextInt();

    System.out.print("Saldo inicial: ");
    Double saldo1 = scanner.nextDouble();
    scanner.nextLine(); 

    CuentaBancaria cuenta1 = new CuentaBancaria(titular1, numeroCuenta1, saldo1);

    System.out.print("\nIngrese el nombre del titular 2: ");
    String titular2 = scanner.nextLine();

    System.out.print("Ingrese el número de cuenta: ");
    int numeroCuenta2 = scanner.nextInt();

    System.out.print("Saldo inicial: ");
    Double saldo2 = scanner.nextDouble();

    CuentaBancaria cuenta2 = new CuentaBancaria(titular2, numeroCuenta2, saldo2);

    System.out.print("\nIngrese la cantidad a depositar en la cuenta 1: ");
    double deposito = scanner.nextDouble();
    cuenta1.depositar(deposito);

    System.out.print("\nIngrese la cantidad a retirar de la cuenta 1: ");
    double retiro = scanner.nextDouble();
    cuenta1.retirar(retiro);

    System.out.print("\nIngrese la cantidad a transferir de la cuenta 1 a la cuenta 2: ");
    double transferencia = scanner.nextDouble();
    cuenta1.transferir(transferencia, cuenta2);

    System.out.println("\n Estado final de las cuentas: ");
    System.out.println("Cuenta 1:");
    cuenta1.mostrarCuenta1();

    System.out.println("\nCuenta 2:");
    cuenta2.mostrarCuenta1();

    scanner.close();
    }
}
