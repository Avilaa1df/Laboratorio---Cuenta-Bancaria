package LaboratorioTallerBanco;

public class CuentaBancaria {

    String numeroCuenta;
    String titular;
    double saldo;

    //Constructor

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    //Metodos get y set

    public String getNumeroCuenta(){
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo (double nuevoSaldo){
        this.saldo = nuevoSaldo;
    }

    //Metodos

    public String describir() {
        return "Cuenta: " + numeroCuenta + " | Titular: " + titular + " | Saldo: $" + saldo;
    }

    public double calcularComision(){
        return 0.0;
    }

    public void realizarRetiro(double monto){
        double nuevoSaldo = saldo - monto;
        setSaldo(nuevoSaldo);
    }
}
