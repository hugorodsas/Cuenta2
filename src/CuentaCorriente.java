//Clase que extiende de Cuenta
public class CuentaCorriente extends Cuenta {
    //Creamos la variable y el constructor
    private double sobregiro;

    public CuentaCorriente(String numeroCuenta, double saldo,
                           String titular, double sobregiro) {

        super(numeroCuenta, saldo, titular);
        if (sobregiro < 0) {
            throw new IllegalArgumentException(
                    "El sobregiro no puede ser negativo."
            );
        }
        this.sobregiro = sobregiro;
    }
    //Sobreescribimos el metodo de retirar
    @Override
    public void retirar(double cantidad) {

        if (cantidad <= 0 || saldo - cantidad < -sobregiro) {
            throw new IllegalArgumentException(
                    "Se supera el límite del sobregiro."
            );
        }

        saldo -= cantidad;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Sobregiro máximo: " + sobregiro);
    }
}
