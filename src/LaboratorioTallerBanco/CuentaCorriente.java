package LaboratorioTallerBanco;

public class CuentaCorriente extends CuentaBancaria{

    private  double comisionPorTransaccion;
    private double limiteSOBREGIRO;

    //Constructor

    public CuentaCorriente(String numeroCuenta, String titular, double saldo, double comisionPorTransaccion, double limiteSOBREGIRO) {
        super(numeroCuenta, titular, saldo);
        this.comisionPorTransaccion = comisionPorTransaccion;
        this.limiteSOBREGIRO = limiteSOBREGIRO;
    }

    //Metodos sobreescritos

    @Override

    public String describir(){
        return super.describir() + "| Comisión por transacción:" + comisionPorTransaccion;
    }

    public double calcularComision(){
        return comisionPorTransaccion;
    }

    public void realizarRetiro(double monto){
        double limite = saldo - monto;

        if(limite<0){
            limite = limite * -1;

            if(limite > limiteSOBREGIRO){
                System.out.println("El retiro no se pudo realizar porque este supera el limte de sobregiro");
                return;
            }
        }else{
            this.saldo = saldo - monto - comisionPorTransaccion;
            setSaldo(this.saldo);
        }
    }
}
