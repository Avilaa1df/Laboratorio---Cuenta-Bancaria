package LaboratorioTallerBanco;

public class CuentaInversion extends CuentaBancaria{

    private double tasaAnual;
    private int plazoMeses;
    private double penalizacionRetiroAnticipado;

    //Constructor

    public CuentaInversion(String numeroCuenta, String titular, double saldo, double tasaAnual, int plazoMeses, double penalizacionRetiroAnticipado) {
        super(numeroCuenta, titular, saldo);
        this.tasaAnual = tasaAnual;
        this.plazoMeses = plazoMeses;
        this.penalizacionRetiroAnticipado = penalizacionRetiroAnticipado;
    }

    //Metodos sobreescritos

    @Override

    public String describir(){
        return super.describir() + "| Plazo:" + plazoMeses + "| Tasa anual:" + tasaAnual;
    }

    public double calcularComision(){
        return penalizacionRetiroAnticipado;
    }

    public void realizarRetiro(double monto){
        this.saldo = saldo - monto - penalizacionRetiroAnticipado;
        setSaldo(this.saldo);
    }

    public double calcularComision(int mesesTranscurridos){
        if(mesesTranscurridos >= plazoMeses){
            return 0.0;
        }else{
            return calcularComision();
        }
    }
}
