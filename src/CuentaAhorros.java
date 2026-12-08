//Clase que extiende de Cuenta
public class CuentaAhorros extends Cuenta {
    //Creamos la variable y el constructor
    private double interes;

    public CuentaAhorros(String numeroCuenta, double saldo,
                         String titular, double interes) {

        super(numeroCuenta, saldo, titular);
        this.interes = interes;
    }
    //hacemos los metodos de aplicarInterese y mostrarInformacion
    public void aplicarInteres() {
        saldo += saldo * interes / 100;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Interés: " + interes + "%");
    }
}
