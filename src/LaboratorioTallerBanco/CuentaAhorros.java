package LaboratorioTallerBanco;

public class CuentaAhorros extends CuentaBancaria{

    private double tasaInteresMensual;
    private double saldoMinimo;

    //Constructor

    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteresMensual, double saldoMinimo) {
        super(numeroCuenta, titular, saldo);
        this.tasaInteresMensual = tasaInteresMensual;
        this.saldoMinimo = saldoMinimo;
    }

    //Metodos propios de la clase

    public double calcularInteresDelMes(){
        return (getSaldo() * (tasaInteresMensual / 100));
    }

    //Metodos sobreescritos

    @Override

    public String describir(){
        return super.describir() + " | Tasa mensual: " + tasaInteresMensual + "%";
    }

    public double calcularComision(){
        if( saldo >= saldoMinimo){
            return 0.0;
        }else{
            return 12000.0;
        }
    }

    public void realizarRetiro(double monto, boolean esUrgente){
        this.saldo = saldo - monto;

        if(esUrgente && this.saldo < saldoMinimo){
            this.saldo= this.saldo - calcularComision();
        }

        setSaldo(this.saldo);
    }
}
