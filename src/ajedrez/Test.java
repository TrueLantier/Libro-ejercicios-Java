package ajedrez;

public class Test {
    // El negro vale +10 para diferenciar.
    private static int V = 0;
    private static int PN = 11, PB = 1;
    private static int TN = 15, TB = 5;
    private static int CN = 12, CB = 2; // Por el bien de la trama.
    private static int AN = 13, AB = 3;
    private static int DN = 19, DB = 9;
    private static int RN = 20, RB = 10;

    int[][] tablero = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
    };

    // =========================================================================
// CASO 1: Tablero vacío -> Esperado: false
// =========================================================================
    int[][] tablero1 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 2: Torre blanca en misma fila -> Esperado: true
// =========================================================================
    public static int[][] tablero2 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, RN, V, V, TB },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, TB, V, V, V }
    };

    // =========================================================================
// CASO 3: Alfil blanco en diagonal -> Esperado: true
// =========================================================================
    int[][] tablero3 = {
            { V, V, V, V, V, V, V, V },
            { V, AB, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, RN, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 4: Dama blanca en vertical -> Esperado: true
// =========================================================================
    int[][] tablero4 = {
            { V, V, V, V, V, DB, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, RN, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 5: Caballo blanco en forma de L -> Esperado: true
// =========================================================================
    int[][] tablero5 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, CB, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, RN, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 6: Peón blanco atacando en diagonal -> Esperado: true
// =========================================================================
    int[][] tablero6 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, RN, V, V, V, V },
            { V, V, PB, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 7: Piezas alineadas incorrectamente -> Esperado: false
// =========================================================================
    int[][] tablero7 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, AB, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, RN, V, V, V },
            { V, TB, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 8: Caballo en diagonal (no salta en L) -> Esperado: false
// =========================================================================
    int[][] tablero8 = {
            { RN, V, V, V, V, V, V, V },
            { V, CB, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 9: Peón blanco por detrás del rey negro -> Esperado: false
// =========================================================================
    int[][] tablero9 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, PB, V, V, V, V, V },
            { V, V, V, RN, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 10: Rey en esquina y piezas mal orientadas -> Esperado: false
// =========================================================================
    int[][] tablero10 = {
            { V, AB, V, V, V, V, TB, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, RN }
    };

    // =========================================================================
// CASO 11: Torre bloqueada por pieza negra -> Esperado: false
// =========================================================================
    int[][] tablero11 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { TB, V, V, V, TN, V, V, RN }
    };

    // =========================================================================
// CASO 12: Torre bloqueada por pieza blanca -> Esperado: false
// =========================================================================
    int[][] tablero12 = {
            { V, V, V, V, V, V, V, TB },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, PB },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, RN },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 13: Alfil bloqueado en diagonal -> Esperado: false
// =========================================================================
    int[][] tablero13 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, AB, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, CN, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, RN, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 14: Dama bloqueada pero Caballo da jaque -> Esperado: true
// =========================================================================
    int[][] tablero14 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { DB, V, PN, RN, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, CB, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 15: Dos atacantes, uno bloqueado y otro libre -> Esperado: true
// =========================================================================
    int[][] tablero15 = {
            { TB, V, TN, V, RN, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, AB, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 16: Doble amenaza (Peón + Caballo) -> Esperado: true
// =========================================================================
    int[][] tablero16 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, CB, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, RN, V, V, V },
            { V, V, V, PB, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 17: Tablero muy poblado pero sin amenaza -> Esperado: false
// =========================================================================
    int[][] tablero17 = {
            { RB, V, V, V, V, V, V, DB },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, AB, V, V, V, V, V, V },
            { TB, V, V, V, PN, V, V, V },
            { V, V, V, PN, RN, PN, V, V }
    };

    // =========================================================================
// CASO 18: Pasillo diagonal estrecho con bloqueos falsos -> Esperado: true
// =========================================================================
    int[][] tablero18 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { TB, PN, RN, V, V, V, V, V },
            { V, V, PN, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, DB, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V }
    };

    // =========================================================================
// CASO 19: Pieza blanca "clavada" geométricamente -> Esperado: true
// =========================================================================
    int[][] tablero19 = {
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, TN },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { RN, V, V, V, V, V, V, TB },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, V },
            { V, V, V, V, V, V, V, RB }
    };

    // =========================================================================
// CASO 20: Tablero casi lleno con una única rendija diagonal ganadora -> Esperado: true
// =========================================================================
    int[][] tablero20 = {
            { RN, V, TN, V, V, TB, V, V },
            { PN, V, PN, V, PN, V, PN, V },
            { V, PB, V, V, CN, V, PN, V },
            { PN, V, V, V, V, V, V, PN },
            { DB, PN, V, V, V, V, V, V },
            { PN, V, V, V, V, V, PN, V },
            { V, V, V, V, V, CB, V, V },
            { V, V, V, V, V, V, V, AB }
    };
}
