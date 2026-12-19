package ejemplo.repaso.matriz;

public class ejercicio9 {
    static int[][] insertar(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = (int) (Math.random() * 101);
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

    static int[][] mover(int[][] matriz) {
        int caja = 0;
        int almacen=0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (i == matriz.length-1 && j == matriz[matriz.length-1].length-1) {
                    almacen=matriz[i][j];
                    matriz[i][j]=caja;
                    matriz[0][0]=almacen;
                }
                else {
                    almacen=matriz[i][j];
                    matriz[i][j]=caja;
                    caja=almacen;
                }
            }

        }
        return matriz;
    }

    static void main() {
        int[][] matriz = new int[12][12];
        /*int[][] matriz = {{1,2,3},
                          {4,5,6},
                          {7,8,9}};*/
        insertar(matriz);
        mostra(matriz);
        System.out.println("---------------------------");
        mover(matriz);
        mostra(matriz);
    }
}
