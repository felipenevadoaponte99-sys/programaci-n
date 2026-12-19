package ejemplo.repaso.matriz;

public class ejercicio12 {

    static int[][] insertar(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = (int) (Math.random() * 101)+200;
            }
        }
        return matriz;
    }
    static void mostra(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
   /* static void mostratreciento(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if(matriz[i][j]==300){
                    System.out.println("si hay un 300 en la columna "+(i+1)+" linea "+(j+1));

                }
            }
        }
    }*/
    static void diagonalSuperiorIzquierda(int[][] matriz) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        double media=0;
        int contado=0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if(i==j){
                    System.out.print(matriz[i][j] + " ");
                    media=matriz[i][j];
                    contado++;
                    if (min>matriz[i][j]){
                        min=matriz[i][j];
                    }
                    if (max<matriz[i][j]){
                        max=matriz[i][j];
                    }
                }
            }
        }
        System.out.print("\nEl valor minimo es "+min+", el maximo "+max+" y la media es "+(media/contado));
    }
    static void diagonalSuperiorDerecha(int[][] matriz) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        double media=0;
        int contado=0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if(j==(matriz[i].length-1)-i){
                    System.out.print(matriz[i][j] + " ");
                    media=matriz[i][j];
                    contado++;
                    if (min>matriz[i][j]){
                        min=matriz[i][j];
                    }
                    if (max<matriz[i][j]){
                        max=matriz[i][j];
                    }
                }
            }
        }
        System.out.print("\nEl valor minimo es "+min+", el maximo "+max+" y la media es "+(media/contado));
    }
    static void diagonalInferiorIzquierda(int[][] matriz) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        double media=0;
        int contado=0;
        for (int i = matriz.length-1; i >= 0; i--) {
            for (int j = 0; j <matriz[i].length; j++) {
                if(j==(matriz[i].length-1)-i){
                    System.out.print(matriz[i][j] + " ");
                    media=matriz[i][j];
                    contado++;
                    if (min>matriz[i][j]){
                        min=matriz[i][j];
                    }
                    if (max<matriz[i][j]){
                        max=matriz[i][j];
                    }
                }
            }
        }
        System.out.print("\nEl valor minimo es "+min+", el maximo "+max+" y la media es "+(media/contado));
    }
    static void diagonalInferiorDerecha(int[][] matriz) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        double media=0;
        int contado=0;
        for (int i = matriz.length-1; i >= 0; i--) {
            for (int j = 0; j <matriz[i].length; j++) {
                if(i==j){
                    System.out.print(matriz[i][j] + " ");
                    media+=matriz[i][j];
                    contado++;
                    if (min>matriz[i][j]){
                        min=matriz[i][j];
                    }
                    if (max<matriz[i][j]){
                        max=matriz[i][j];
                    }
                }
            }
        }
        System.out.print("\nEl valor minimo es "+min+", el maximo "+max+" y la media es "+(media/contado));
    }

    static void main() {
        int[][] matriz = new int[10][10];
        insertar(matriz);
        mostra(matriz);
        //mostratreciento(matriz);
        System.out.println("-----------------------------------------------------");
        System.out.println("Diagonal Superior Izquierda");
        diagonalSuperiorIzquierda(matriz);
        System.out.println("\n-----------------------------------------------------");
        System.out.println("Diagonal Superior Derecha");
        diagonalSuperiorDerecha(matriz);
        System.out.println("\n-----------------------------------------------------");
        System.out.println("Diagonal Inferior Izquierda");
        diagonalInferiorIzquierda(matriz);
        System.out.println("\n-----------------------------------------------------");
        System.out.println("Diagonal Inferior Derecha");
        diagonalInferiorDerecha(matriz);
    }
}
