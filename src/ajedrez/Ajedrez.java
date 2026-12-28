package ajedrez;

/** Se asume que el tablero se entregará correctamente. */

/**
 * DUF que toma una tabla bidimensional de enteros, representando un tablero de ajedrez. Disponemos
 * de las constantes PB (peón blanco), TN (torre negra), etc. (P, T, C, A, R, D). Dicho módulo debe
 * devolver un valor booleano, que indique si el rey negro está amenazado.
 */

import java.util.Arrays;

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

    /**
     * Verifica también la dama.
     * @return
     */
    public static boolean encontrarReyNegro() {
        boolean hayRey = false;
        boolean hayDama = false;
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                if (tablero[i][j] == RN) {
                    if (hayRey) {
                        System.out.println("Hay 2 reyes negros.");
                        return false;
                    }
                    posRey = new int[2];
                    posRey[0] = i;
                    posRey[1] = j;
                    hayRey = true;
                }
                if (tablero[i][j] == DB) {
                    if (hayDama) {
                        System.out.println("Hay 2 damas blancas.");
                        return false;
                    }
                    hayDama = true;
                }
            }
        }
        return hayRey;
    }

    public static void reyAmenazado() {
        if (!encontrarReyNegro()) {
            System.out.println("No hay rey negro.");
            return;
        }

        amenazaPeón();
        amenazaCaballo();
        amenazaAlfil();
        amenazaTorre();
        amenazaDama();

    }

    /** Se asume un tablero blancas abajo y negras arriba. */
    public static void amenazaPeón() {
        for (int i = 0; i < tablero.length; i++) {
            if (tablero[7][i] == PB) {
                System.out.println("Forma imposible, peones blancos en posición incorrecta.");
            }
        }

        for (int i = tablero.length-2; i > 0; i--) {
            for (int j = 0; j < tablero.length; j++) {
                if (tablero[i][j] == PB) {
                    if ( j == 0 && (posRey[0] == i-1) && (posRey[1] == j+1) ){
                        System.out.println("Peón amenaza al Rey: " + Arrays.toString(posRey));
                        System.out.println("Peón --> " + i + " " + j);
                    }
                    if ( j == 7 && (posRey[0] == i-1) && (posRey[1] == j-1) ){
                        System.out.println("Peón amenaza al Rey: " + Arrays.toString(posRey));
                        System.out.println("Peón --> " + i + " " + j);
                    }
                    if ( (j>0 && j<7) && (posRey[0] == i-1) && ((posRey[1]== j+1) || (posRey[1]== j-1))) {
                        System.out.println("Peón amenaza al Rey: " + Arrays.toString(posRey));
                        System.out.println("Peón --> " + i + " " + j);
                    }
                }
            }
        }
    }

    public static void amenazaTorre() {
        int[] torreUno = {-1, -1};
        int[] torreDos = {-1, -1};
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

        if (contador == 2) {
            if (!hayBloqueoFila(torreUno, posRey) && (torreUno[0] == posRey[0])) {
                System.out.println("Torre amenaza al Rey: " + Arrays.toString(posRey));
                System.out.println("Torre --> " + Arrays.toString(torreUno));
            }
            if (!hayBloqueoFila(torreDos, posRey) && (torreDos[0] == posRey[0])) {
                System.out.println("Torre amenaza al Rey: " + Arrays.toString(posRey));
                System.out.println("Torre --> " + Arrays.toString(torreDos));
            }
            if (!hayBloqueoColumna(torreUno, posRey) && (torreUno[1] == posRey[1])) {
                System.out.println("Torre amenaza al Rey: " + Arrays.toString(posRey));
                System.out.println("Torre --> " + Arrays.toString(torreUno));
            }
            if (!hayBloqueoColumna(torreDos, posRey) && (torreDos[1] == posRey[1])) {
                System.out.println("Torre amenaza al Rey: " + Arrays.toString(posRey));
                System.out.println("Torre --> " + Arrays.toString(torreDos));
            }
        }
    }

    public static void amenazaAlfil() {
        int[] alfilUno = {-1, -1};
        int[] alfilDos = {-1, -1};
        int contador = 1;

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                if (tablero[i][j] == AB && contador==1) {
                    alfilUno[0] = i;
                    alfilUno[1] = j;
                    ++contador;
                    continue;
                }
                if (tablero[i][j] == AB && contador==2) {
                    alfilDos[0] = i;
                    alfilDos[1] = j;
                }
            }
        }

        if (contador == 2) {
            jaqueDiagonal(alfilUno, "Alfil");
            if (alfilDos[0] != -1) {
                jaqueDiagonal(alfilDos, "Alfil");
            }
        }
    }

    public static void amenazaDama() {
        int[] dama = {-1, -1};
        int contador = 1;

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                if (tablero[i][j] == DB && contador==1) {
                    dama[0] = i;
                    dama[1] = j;
                    ++contador;
                }
            }
        }

        if (contador == 2) {
            if (!hayBloqueoFila(dama, posRey) && (dama[0] == posRey[0])) {
                System.out.println("Dama amenaza al Rey: " + Arrays.toString(posRey));
                System.out.println("Dama --> " + Arrays.toString(dama));
            }
            if (!hayBloqueoColumna(dama, posRey) && (dama[1] == posRey[1])) {
                System.out.println("Dama amenaza al Rey: " + Arrays.toString(posRey));
                System.out.println("Dama --> " + Arrays.toString(dama));
            }
            jaqueDiagonal(dama, "Dama");
        }
    }

    public static void amenazaCaballo() {
        int[][] jugadasUno = new int[8][2];
        int[][] jugadasDos = new int[8][2];
        int[] caballoUno = {-1, -1};
        int[] caballoDos = {-1, -1};
        int contador = 1;

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                if (tablero[i][j] == CB && contador==1) {
                    caballoUno[0] = i;
                    caballoUno[1] = j;
                    ++contador;
                    continue;
                }
                if (tablero[i][j] == CB && contador==2) {
                    caballoDos[0] = i;
                    caballoDos[1] = j;
                }
            }
        }

        if (contador == 2) {
            jaqueCaballo(caballoUno);
            if (caballoDos[0] != -1) {
                jaqueCaballo(caballoDos);
            }
        }
    }

    @Deprecated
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
            if (tablero[fila][i] != V) {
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
            if (tablero[i][columna] != V) {
                System.out.println("Hay bloqueo columna.");
                return true;
            }
        }
        return false;
    }

    private static boolean hayBloqueoDiagonal(int posUno, int posDos) {
        int min = Math.min(posUno, posDos);
        int max = Math.max(posUno, posDos);
        if (max > 7 || min < 0) {
            /** Array fuera de rango. */
            return false;
        }

        if (tablero[posUno][posDos] != V && tablero[posUno][posDos] != RN) {
            System.out.println("Hay bloqueo diagonal.");
            return true;
        }

        return false;
    }

    private static void jaqueDiagonal(int[] alfil, String ficha) {
        int i = alfil[0];
        int j = alfil[1];
        while (i < tablero.length && j < tablero.length && i >= 0 && j >= 0) {
            if (hayBloqueoDiagonal(i-1, j+1)) {
                break;
            }
            if (i-1 == posRey[0] && j+1 == posRey[1]) {
                System.out.println(ficha + " amenaza al Rey: " + Arrays.toString(posRey));
                System.out.println(ficha + " --> " + Arrays.toString(alfil));
            }
            i--;
            j++;
        }

        i = alfil[0];
        j = alfil[1];
        while (i < tablero.length && j < tablero.length && i >= 0 && j >= 0) {
            if (hayBloqueoDiagonal(i+1, j+1)) {
                break;
            }
            if (i+1 == posRey[0] && j+1 == posRey[1]) {
                System.out.println(ficha + " amenaza al Rey: " + Arrays.toString(posRey));
                System.out.println(ficha + " --> " + Arrays.toString(alfil));
            }
            i++;
            j++;
        }

        i = alfil[0];
        j = alfil[1];
        while (i < tablero.length && j < tablero.length && i >= 0 && j >= 0) {
            if (hayBloqueoDiagonal(i-1, j-1)) {
                break;
            }
            if (i-1 == posRey[0] && j-1 == posRey[1]) {
                System.out.println(ficha + " amenaza al Rey: " + Arrays.toString(posRey));
                System.out.println(ficha + " --> " + Arrays.toString(alfil));
            }
            i--;
            j--;
        }

        i = alfil[0];
        j = alfil[1];
        while (i < tablero.length && j < tablero.length && i >= 0 && j >= 0) {
            if (hayBloqueoDiagonal(i+1, j-1)) {
                break;
            }
            if (i+1 == posRey[0] && j-1 == posRey[1]) {
                System.out.println(ficha + " amenaza al Rey: " + Arrays.toString(posRey));
                System.out.println(ficha + " --> " + Arrays.toString(alfil));
            }
            i++;
            j--;
        }
    }

    private static void jaqueCaballo(int[] caballo) {
        // Ver si las posiciones de los caballos coincide con la del rey.
        int i = caballo[0];
        int j = caballo[1];

        int[][] posiciones = {
                {i-2, j-1},
                {i-2, j+1},
                {i-1, j-2},
                {i+1, j-2},
                {i+2, j-1},
                {i+2, j+1},
                {i-1, j+2},
                {i+1, j+2}
        };

        for (int[] posición: posiciones) {
            if (posición[0] < 0 || posición[0] > 7 || posición[1] < 0 || posición[1] > 7) {
                continue;
            }
            if (posición[0] == posRey[0] && posición[1] == posRey[1]) {
                System.out.println("Caballo" + " amenaza al Rey: " + Arrays.toString(posRey));
                System.out.println("Caballo" + " --> " + Arrays.toString(caballo));

            }
        }
    }
}
