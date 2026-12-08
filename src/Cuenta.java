public class Cuenta {
    //Creamos las variables y el constructor
    private String numeroCuenta,titular;
    protected double saldo;

    public Cuenta(String numeroCuenta, double saldo, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }
    //Hacemos los metodos de ingresar, retirar y mostrarInformacion
    public void ingresar(double cantidad) {

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor que 0."
            );
        }

        saldo += cantidad;
    }

    public void retirar(double cantidad) {

        if (cantidad <= 0 || cantidad > saldo) {
            throw new IllegalArgumentException(
                    "No se puede realizar el retiro."
            );
        }

        saldo -= cantidad;
    }

    public void mostrarInformacion() {
        System.out.println("Cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
    }

    public double getSaldo() {
        return saldo;
    }
}
