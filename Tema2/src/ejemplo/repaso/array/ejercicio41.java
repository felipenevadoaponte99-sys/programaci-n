package ejemplo.repaso.array;

import java.util.Scanner;

public class ejercicio41 {
    static Scanner teclado = new Scanner(System.in);

    static void arrayTrianguloEntero(int altura){
        int[] array= new int[altura];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void arrayTrianguloHueco(int altura){
        int[] array= new int[altura];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length-i; j++) {
                if (i==0 || i==array.length-1 || j==0 || j==(array.length-i)-1){
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    static void arrayTrianguloEnteroOtroLado(int altura){
        int[] array= new int[altura];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                if (j>=i){
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    static void arrayTrianguloHuecotroLado(int altura){
        int[] array= new int[altura];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                if (j>=i){
                    if (i==0 || i==j || i==array.length-1 || j==array.length-1){
                        System.out.print("*");
                    }else {
                        System.out.print(" ");
                    }
                }else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    static void arrayExteriorTrianguloEntero(int altura){
        int[] array= new int[altura];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < ((array.length*2)-1); j++) {
                if (j<=i || j>=((array.length*2)-i)-2){
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    static void arrayExteriorTrianguloHueco(int altura){
        int[] array= new int[altura];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < ((array.length*2)-1); j++) {
                if (j==i || j==0 || j==((array.length*2)-i)-2 || j==((array.length*2))-2 || i==array.length-1){
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    static void arrayInteriorTrianguloEntero(int altura){
        int[] array= new int[altura];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < ((array.length*2)-1); j++) {
                if (j<i || j>((array.length*2)-i)-2){
                    System.out.print(" ");
                }else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
    static void arrayInteriorTrianguloHueco(int altura){
        int[] array= new int[altura];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < ((array.length*2)-1); j++) {
                if (i==0 ||j==i || j==((array.length*2)-i)-2){
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    static void main (){
        System.out.print("Introduzca la altura de la figura>");
        int altura = teclado.nextInt();
        arrayTrianguloEntero(altura);
        System.out.println();
        arrayTrianguloHueco(altura);
        System.out.println();
        arrayTrianguloEnteroOtroLado(altura);
        System.out.println();
        arrayTrianguloHuecotroLado(altura);
        System.out.println();
        arrayExteriorTrianguloEntero(altura);
        System.out.println();
        arrayExteriorTrianguloHueco(altura);
        System.out.println();
        arrayInteriorTrianguloEntero(altura);
        System.out.println();
        arrayInteriorTrianguloHueco(altura);
    }
}
