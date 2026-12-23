package ajedrez;

/** Se asume que el tablero se entregará correctamente. */

import java.util.Arrays;

/**
 * DUF que toma una tabla bidimensional de enteros, representando un tablero de ajedrez. Disponemos
 * de las constantes PB (peón blanco), TN (torre negra), etc. (P, T, C, A, R, D). Dicho módulo debe
 * devolver un valor booleano, que indique si el rey negro está amenazado.
 */

public class Ajedrez {
    private static int[][] tablero;
    private static int filaRey;
    private static int columnaRey;

    private static int V = 0;
    private static int PN = 11, PB = 1;
    private static int TN = 15, TB = 5;
    private static int CN = 12, CB = 2; // Por el bien de la trama.
    private static int AN = 13, AB = 3;
    private static int DN = 19, DB = 9;
    private static int RN = 20, RB = 10;
    private static int[] posRey;

    public static void asignarTablero(int[][] tablero) {
        Ajedrez.tablero = tablero;
    }

    public static boolean encontrarReyNegro() {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                if (tablero[i][j] == RN) {
                    posRey = new int[2];
                    posRey[0] = i;
                    posRey[1] = j;
                    return true;
                }
            }
        }
        System.out.println("No hay rey negro.");
        return false;
    }

    public static void reyAmenazado() {
        if (!encontrarReyNegro()) {
            return;
        }

        amenazaPeón();
        amenazaTorre();


    }

    public static void amenazaTorre() {
        int[] torreUno = new int[2];
        int[] torreDos = new int[2];
        int contador = 1;

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                if (tablero[i][j] == TB && contador==1) {
                    torreUno[0] = i;
                    torreUno[1] = j;
                    ++contador;
                    continue;
                }
                if (tablero[i][j] == TB && contador==2) {
                    torreDos[0] = i;
                    torreDos[1] = j;
                }
            }
        }

        if (torreUno[0] == posRey[0] || torreDos[0] == posRey[0]) {
            if (hayBloqueoFila(torreUno, posRey) || hayBloqueoFila(torreDos, posRey)) {
                // Defecto de diseño.
            }   else {
                System.out.println("Torre amenaza al Rey --> Filas.");
            }
        }

        if (torreUno[1] == posRey[1] || torreDos[1] == posRey[1]) {
            if (hayBloqueoColumna(torreUno, posRey) || hayBloqueoColumna(torreDos, posRey)) {
                // Defecto de diseño.
            }   else {
                System.out.println("Torre amenaza al Rey --> Columnas.");
            }
        }
    }

    public static void amenazaPeón() {

    }

    private static int[] encontrarFicha(int num) {
        int[] posiciones = new int[2];
        switch (num){
            case 1:
                for (int i = 0; i < tablero.length; i++) {
                    for (int j = 0; j < tablero.length; j++) {
                        if (tablero[i][j] == 1) {
                            posiciones[0] = i;
                            posiciones[1] = j;
                        }
                    }
                }
                break;
            case 5:

        }

        return posiciones;
    }

    private static boolean hayBloqueoFila(int[] posFicha, int[] posRey) {
        int cMenor = Math.min(posFicha[1], posRey[1]);
        int cMayor = Math.max(posFicha[1], posRey[1]);
        int fila = posFicha[0];

        for (int i = cMenor+1; i < cMayor; i++) {
            if (tablero[fila][i] != 0) {
                System.out.println("Hay bloqueo fila.");
                return true;
            }
        }
        return false;
    }

    private static boolean hayBloqueoColumna(int[] posFicha, int[] posRey) {
        int fMenor = Math.min(posFicha[0], posRey[0]);
        int fMayor = Math.max(posFicha[0], posRey[0]);
        int columna = posFicha[1];

        for (int i = fMenor+1; i < fMayor; i++) {
            if (tablero[i][columna] != 0) {
                System.out.println("Hay bloqueo columna.");
                return true;
            }
        }
        return false;
    }
}
