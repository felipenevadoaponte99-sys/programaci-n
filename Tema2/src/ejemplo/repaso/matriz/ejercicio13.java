package ejemplo.repaso.matriz;

public class ejercicio13 {
    static int[][] insertar(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = (int) (Math.random() * 71)+140;
            }
        }
        return matriz;
    }
    static void mostra(int[][] matriz, String[] pais) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        int media=0;
        int contado=0;
        for (int i = 0; i < matriz.length; i++) {
            System.out.print(pais[i] + ": ");
            for (int j = 0; j < matriz[i].length; j++) {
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
            System.out.print("| ");
            //System.out.print(media+" ");
            System.out.print((media/contado)+" ");
            System.out.print(min+" ");
            System.out.print(max);
            contado=0;
            System.out.println();
        }
    }
    static void main() {
        String [] pais = {"España", "Rusia", "Japón", "Australia"};
        int [][]matriz = new int[4][10];
        insertar(matriz);
        mostra(matriz, pais);

    }
}
