public class CuentaBancaria {
    // Atributo privado
    private double saldo;

    // Método para depositar dinero
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
        }
    }

    // Método para retirar dinero (valida que no se retire más de lo disponible)
    public boolean retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            return true;
        }
        return false;
    }

    // Método getter para obtener el saldo
    public double getSaldo() {
        return saldo;
    }
}
