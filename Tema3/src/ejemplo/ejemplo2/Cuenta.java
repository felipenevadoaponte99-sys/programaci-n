package ejemplo.ejemplo2;

public class Cuenta {

    private double saldo;
    private int contadorReintegro;
    private int contadorIngreso;

    public Cuenta(double saldo) {

        this.saldo = saldo;
        contadorIngreso = 0;
        contadorReintegro = 0;

    }

    public void reintegro(double cantidad) throws MaquinaException {

        if (cantidad > 0 && cantidad <= saldo) {
            saldo = saldo - cantidad;
            contadorReintegro++;
        } else {
           throw new MaquinaException("La cantidad introducida no es valida");
            //System.out.println("La cantidad introducida no es valida");
        }

    }

    public void ingreso(double cantidad) throws MaquinaException {

        if (cantidad > 0) {
            saldo = saldo + cantidad;
            contadorIngreso++;
        } else {
            throw new MaquinaException("La cantidad introducida no es valida");
            //System.out.println("La cantidad introducida no es valida");
        }

    }

    public double getSaldo() {
        return saldo;
    }

    public int getContadorReintegro() {
        return contadorReintegro;
    }

    public int getContadorIngreso() {
        return contadorIngreso;
    }

}
