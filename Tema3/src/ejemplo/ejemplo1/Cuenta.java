package ejemplo.ejemplo1;

public class Cuenta {
    private double saldo;
    private double contReintegro;
    private double contIngreso;
    private int menu;

    public Cuenta(double s){
        saldo=s;
        contIngreso=0;
        contReintegro=0;
        menu=0;
    }
    /*o*/
    /*public Cuenta(double saldo){
        this.saldo= saldo;
    }*/

    public double getSaldo() {
        return saldo;
    }

    public String mostraMenu(){
        return ("1. Hacer un reintegro, se pedirá la cantidad a retirar.\n" +
                "2. Hacer un ingreso, se pedirá la cantidad a ingresar.\n"+
        "3. Consultar el saldo y el número de reintegros e ingresos realizados.\n"+
        "4. Finalizar las operaciones. Debe confirmar si realmente desea" +
                "salir e informar del saldo al final de todas las operaciones.");
    }

    /*public int setMenus(int m){
        switch (m){
            case 1:
                System.out.println("1");
                break;
            case 2:
                System.out.println("2");
                break;
            case 3:
                System.out.println("3");
                break;
            case 4:
                System.out.println("4");
                break;
            default:
                System.out.println("Error");
                break;
        }
    }*/

    static void main(){
        Cuenta s =new Cuenta(100);
        System.out.println("tu saldo es de "+s.getSaldo());
        System.out.println(s.mostraMenu());
        //s.setMenus(1);
    }
}
