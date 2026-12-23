package ajedrez;

/** Se asume que el tablero se entregará correctamente. */

/**
 * DUF que toma una tabla bidimensional de enteros, representando un tablero de ajedrez. Disponemos
 * de las constantes PB (peón blanco), TN (torre negra), etc. (P, T, C, A, R, D). Dicho módulo debe
 * devolver un valor booleano, que indique si el rey negro está amenazado.
 */

public class Ajedrez {
    private static int[][] tablero;
    private static int filaRey;
    private static int columnaRey;

    public static void asignarTablero(int[][] tablero) {
        Ajedrez.tablero = tablero;
    }

    public static boolean encontrarReyNegro() {
        for (int[] ints : tablero) {
            for (int j = 0; j < tablero.length; j++) {
                if (ints[j] == 20) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean amenazaTorre() {


        return false;
    }

    public static boolean amenazaPeón() {
        return false;
    }

    public static boolean reyAmenazado() {
        if (!encontrarReyNegro()) {
            System.out.println("No hay rey negro.");
            return false;
        }

        return true;
    }

    private static int[] encontrarFicha(int num) {
        int[] posiciones = new int[2];
        switch (num){
            case 11:
                for (int i = 0; i < tablero.length; i++) {
                    for (int j = 0; j < tablero.length; j++) {
                        if (tablero[i][j] == 11) {
                            posiciones[0] = i;
                            posiciones[1] = j;
                        }
                    }
                }
        }

        return posiciones;
    }

    private static boolean hayBloqueoFila(int[] posFicha, int[] posRey) {
        int cMenor = Math.min(posFicha[1], posRey[1]);
        int cMayor = Math.max(posFicha[1], posRey[1]);
        int fila = posFicha[0];

        for (int i = cMenor+1; i < cMayor; i++) {
            if (tablero[fila][i] != 0) {
                return true;
            }
        }
        return false;
    }
}
