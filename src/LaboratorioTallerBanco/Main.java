package LaboratorioTallerBanco;

public class Main {
    public static void main(String[] args) {

        //Variables
        CuentaBancaria cuenta1 = new CuentaAhorros("001", "Daniel", 5000000.0, 2.5, 10000.0);
        CuentaBancaria cuenta2 = new CuentaCorriente("002", "Julian", 40000.0, 3000.0, 500.0 );
        CuentaBancaria cuenta3 = new CuentaInversion("003", "Erick", 700000.0, 11.5, 6, 250.0);

        //Descripcion de cada cuenta
        System.out.println(cuenta1.describir());
        System.out.println(cuenta2.describir());
        System.out.println(cuenta3.describir());

        //Calculo de comision de cada cuenta
        System.out.println(cuenta1.calcularComision());
        System.out.println(cuenta2.calcularComision());
        System.out.println(cuenta3.calcularComision());

        //Retiros
        cuenta1.realizarRetiro(500000.0);
        cuenta2.realizarRetiro(500000.0);
        cuenta3.realizarRetiro(500000.0);

        System.out.println(cuenta1.getSaldo());
        System.out.println(cuenta2.getSaldo());
        System.out.println(cuenta3.getSaldo());


        /*
        Rta: El declarar cada objeto como una variable de CuentaBancaria da la ventaja de poder
        interactuar con varios tipos de objetos sin necesidad de conocer las especificaciones
        que diferencian a cada objeto.
         */

    }
}
