import ejemplo.MiEntradaSalida;

import java.util.Scanner;
public class Buscaminas {
    static Scanner teclado = new Scanner(System.in);
    static int [][] tabla(int columna, int fila, int bomba){
        int colocado=0;
        int [][] tabla=new int[columna][fila];
        for (int i = 0; i < tabla.length; i++) {
            for (int j = 0; j < tabla[i].length; j++) {
                if (i == 0) {
                    System.out.print(""+(j)+" ");
                    continue;
                }
                if (j == 0) {
                    System.out.print(i);
                    continue;
                }
                int numeroAleatorio = (int) (Math.random() * 6)+1;
                if (numeroAleatorio>5 && colocado<bomba){
                    tabla[i][j]=1;
                    colocado++;
                }else {
                    tabla[i][j]=0;
                }
                System.out.print(" "+tabla[i][j]/*" *"*/);
            }
            System.out.println();
        }
        //System.out.println(bomba);

        return tabla;
    }

    static void main(){
        int columna;
        int fila;
        int bomba;

        System.out.println("seleccione la dificultad(fácil-1, moderado-2, difícil-3 y imposible-4)");
        int dificultad= teclado.nextInt();
        switch (dificultad){
            case 1:
                System.out.println("fácil");
                columna=10;
                fila=10;
                bomba=(columna*fila)/10;
                tabla(columna,fila,bomba);
                break;
            case 2:
                System.out.println("moderado");
                columna=16;
                fila=16;
                bomba=(columna*fila)/15;
                tabla(columna,fila,bomba);
                break;
            case 3:
                System.out.println("difícil");
                columna=22;
                fila=22;
                bomba=(columna*fila)/25;
                tabla(columna,fila,bomba);
                break;
            case 4:
                System.out.println("imposible");
                columna=26;
                fila=26;
                bomba=(columna*fila)/36;
                tabla(columna,fila,bomba);
                break;
            default:
        }

    }
}
