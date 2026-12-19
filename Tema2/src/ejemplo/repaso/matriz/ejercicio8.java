package ejemplo.repaso.matriz;

import java.util.Scanner;

public class ejercicio8 {
    /*
Escribe un programa que, dada una posición en un tablero de ajedrez, nos diga
a qué casillas podría saltar un alfil que se encuentra en esa posición. Como se
indica en la figura, el alfil se mueve siempre en diagonal. El tablero cuenta con
64 casillas. Las columnas se indican con las letras de la “a” a la “h” y las filas
se indican del 1 al 8
    */
    static Scanner teclado = new Scanner(System.in);

    static void posiciones(String posicion, String[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                int numero = 8 - i;
                String respuesta = numero + matriz[i][j];
                if (respuesta.equals(posicion)) {
                    for (int k = i - matriz.length; k <= i + matriz.length; k++) {
                        for (int l = j - matriz[i].length; l <= j + matriz[i].length; l++) {
                            if (k == i && l == j || k == i && l < j
                                    || k < i && l == j || k > i && l == j || k == i && l > j) {
                                continue;
                            }
                            if (k >= 0 && k < matriz.length && l >= 0 && l < matriz[k].length) {
                                //comprobar si el numero es par
                                if (k == l) {
                                    System.out.print((8 - k) + matriz[k][l] + " ");
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    static void main() {
        String[][] matriz = {
                {"a", "b", "c", "d", "e", "f", "g", "h"},
                {"a", "b", "c", "d", "e", "f", "g", "h"},
                {"a", "b", "c", "d", "e", "f", "g", "h"},
                {"a", "b", "c", "d", "e", "f", "g", "h"},
                {"a", "b", "c", "d", "e", "f", "g", "h"},
                {"a", "b", "c", "d", "e", "f", "g", "h"},
                {"a", "b", "c", "d", "e", "f", "g", "h"},
                {"a", "b", "c", "d", "e", "f", "g", "h"},
        };
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                int numero = 8 - i;
                System.out.print(numero + matriz[i][j] + " ");
            }
            System.out.println();
        }
        System.out.print("posicion>");
        String posicion = teclado.nextLine();
        posiciones(posicion, matriz);
        /*System.out.print("\nIntroduzca la posición del alfil, por ejemplo d5: ");
        String posicionAlfil = teclado.nextLine();
        int columnaAlfil = (int) (posicionAlfil.charAt(0)) - 96;
        int filaAlfil = (int) (posicionAlfil.charAt(1)) - 48;
        System.out.println("El alfil puede moverse a las siguientes posiciones:");
        for (int fila = 8; fila >= 1; fila--) {
            for (int columna = 1; columna <= 8; columna++) {
                if ((Math.abs(filaAlfil - fila) == Math.abs(columnaAlfil - columna))
                        && (!((filaAlfil == fila) && (columnaAlfil == columna)))) {
                    System.out.print((char) (columna + 96) + "" + fila + " ");
                }
            }
        }*/
    }
}
