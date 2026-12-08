public class TestCuenta {

    public static void main(String[] args) {
        //Hacemos el main
        CuentaAhorros ahorros = new CuentaAhorros("AH001", 1000, "Ana", 3);

        ahorros.aplicarInteres();

        System.out.println("Ahorros tras interés: " + ahorros.getSaldo());

        CuentaCorriente corriente = new CuentaCorriente("CC001", 1000, "Luis", 500);

        corriente.retirar(1200);

        System.out.println("Corriente tras retirar 1200: " + corriente.getSaldo());

        try {
            corriente.retirar(400);

        } catch (IllegalArgumentException e) {
            System.out.println("Retiro rechazado: " + e.getMessage());
        }

        Cuenta cuenta = new Cuenta("C001", 100, "Marta");

        try {
            cuenta.retirar(150);

        } catch (IllegalArgumentException e) {
            System.out.println("Retiro rechazado: " + e.getMessage());
        }
    }
}
