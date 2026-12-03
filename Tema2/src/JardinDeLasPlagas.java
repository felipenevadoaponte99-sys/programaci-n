public class JardinDeLasPlagas {
    static final int FLOR=1;
    static final int AGUA=2;
    static final int ABEJA=5;
    static final int HIERVA=3;
    static final int GUSANO=4;

    static void busca(int[][] jardin) {
        boolean forece = false;
        for (int i = 0; i < jardin.length; i++) {
            for (int j = 0; j < jardin[i].length; j++) {
                if (jardin[i][j] == FLOR) {
                    boolean florecera = hayAgua(jardin, i, j) && hayAbeja(jardin, i, j) && (!hayHierva(jardin, i, j) || hayGusano(jardin, i, j));
                    if (florecera) {
                        System.out.println("La flor de la posición " + i + "," + j + " florecerá");
                    }
                }
            }
        }
    }
    static boolean hayAgua(int[][] jardin, int i, int j) {
        for (int k = i - 1; k <= i + 1; k++) {
            for (int l = j - 1; l <= j + 1; l++) {
                if (k >= 0 && k < jardin.length && l >= 0 && l < jardin[k].length) {
                    if (jardin[k][l] == AGUA) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static boolean hayAbeja(int[][] jardin, int i, int j) {
        for (int k = i - 3; k <= i + 3; k++) {
            for (int l = j - 3; l <= j + 3; l++) {
                if (k >= 0 && k < jardin.length && l >= 0 && l < jardin[k].length) {
                    if (jardin[k][l] == ABEJA) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static boolean hayHierva(int[][] jardin, int i, int j) {
        for (int k = i - 1; k <= i + 1; k++) {
            for (int l = j - 1; l <= j + 1; l++) {
                if (k >= 0 && k < jardin.length && l >= 0 && l < jardin[k].length) {
                    if (jardin[k][l] == HIERVA) {
                        hayGusano(jardin, k, l);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static boolean hayGusano(int[][] jardin, int i, int j) {
        for (int k = i - 1; k <= i + 1; k++) {
            for (int l = j - 1; l <= j + 1; l++) {
                if (k >= 0 && k < jardin.length && l >= 0 && l < jardin[k].length) {
                    if (jardin[k][l] == GUSANO) {
                        return true;
                    }
                }
            }
        }
        return false;
    }


    static void main() {
        int[][] jardin = {
                {1, 0, 0, 0, 1, 0, 0, 0, 2, 1, 1, 0, 0, 5, 0},
                {0, 2, 0, 5, 0, 0, 3, 0, 1, 0, 0, 0, 1, 0, 0},
                {3, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 2, 4},
                {0, 0, 2, 0, 0, 0, 0, 0, 2, 1, 3, 0, 0, 0, 1},
                {0, 0, 1, 0, 0, 0, 3, 0, 1, 0, 0, 0, 0, 0, 3},
                {4, 3, 0, 0, 0, 2, 1, 0, 0, 0, 0, 5, 0, 0, 0},
                {1, 2, 0, 5, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1},
                {3, 0, 0, 0, 0, 0, 2, 1, 4, 0, 0, 0, 1, 0, 0},
                {2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 3, 0},
                {0, 0, 5, 1, 0, 0, 0, 5, 0, 3, 0, 0, 1, 0, 0},
                {1, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 5, 2, 4, 0},
                {0, 0, 1, 3, 0, 0, 1, 0, 0, 1, 0, 0, 1, 3, 0},
                {0, 1, 2, 1, 0, 0, 0, 0, 0, 2, 3, 1, 0, 0, 1},
                {1, 3, 4, 0, 0, 5, 0, 0, 1, 0, 0, 0, 0, 4, 2}
        };
        busca(jardin);
    }
}
