package ejemplo.ejemplo1;

public class Rectangulo {
    private double largo;
    private double ancho;
    public Rectangulo(){
        largo=1;
        ancho=1;
    }
    public Rectangulo(double l, double a){
        largo=l;
        ancho=a;
    }

    public void setLargo(double l) {
        largo = l;
    }

    public double getLargo() {
        return largo;
    }

    public double perimetro(){
        return (largo+ancho)*2;
    }

    public double area(){
        return largo*ancho;
    }

    @Override
    public String toString() {
        return " lon "+largo;
    }

    static void main(){
        Rectangulo r =new Rectangulo();
        System.out.println(r);

        Rectangulo r2 =new Rectangulo(3, 4);
        System.out.println(r2);
        r2.setLargo(88);
        System.out.println(r2.getLargo());

        Rectangulo r3 =new Rectangulo(2, 2);
        System.out.println("perimetro "+r3.perimetro());
        System.out.println("area "+r3.area());
    }
}
