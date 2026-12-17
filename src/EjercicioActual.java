import java.util.Scanner;

public class EjercicioActual {
    public static void main(String[] args){
        int[] tabla = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println(búsquedaBinaria(tabla, 3, 0, tabla.length-1));

        int V = 0;
        int PN = 1, PB = 1;
        int TN = 5, TB = 5;
        //int CN
        int AN = 3, AB = 3;
        int DN = 9, DB = 9;
        int RN = 10, RB = 10;

        int[][] tablero = {
                { DB, V, V, V, V, V, V, RN },
                { V, V, V, V, V, V, V, V },
                { V, V, V, V, V, V, V, V },
                { V, V, V, V, V, V, V, V },
                { V, V, V, V, V, V, V, V },
                { V, V, V, V, V, V, V, V },
                { V, V, V, V, V, V, V, V },
                { V, V, V, V, V, V, V, V },
        };

    }

    static boolean ajedrez(int[][] tablero) {
        boolean hay_jake;
        if (suma_matriz(tablero[0]) == 19) {
            hay_jake = true;
        }   else hay_jake = false;

        return hay_jake;
    }

    static int búsquedaBinaria(int[] tabla, int num, int start, int end) {
        int medio = (start + end) / 2;
        if (num == medio) {
            return medio;
        }   else {
            if (num < medio) {
                end = medio;
            }   else {
                start = medio;
            }
            return búsquedaBinaria(tabla, num, start, end);
        }
    }

    static int fibonacci(int n, int a, int b) {
        if (n == 0) return a;
        if (n == 1) return b;

        return fibonacci(n-1, a, b) + fibonacci(n-2, a, b);
    }

    static int fibonacci(int n) {
        if (n == 0) return 1;
        if (n == 1) return 1;

        return fibonacci(n-1) + fibonacci(n-2);
    }

    static int aciertos(int[] apuesta, int[] ganadores) {
        int aciertos = 0;
        for (int i = 0; i < apuesta.length; i++) {
            for (int j = 0; j < ganadores.length; j++) {
                if (apuesta[i] == ganadores[j]) ++aciertos;
            }
        }
        return aciertos;
    }

    static int[] ordenarMayor(int[] array) {
        int guardar;
        for (int i = 0; i < array.length; i++) {
            for (int j = i; j < array.length; j++) {
                if (array[i] < array[j]) {
                    guardar = array[i];
                    array[i] = array[j];
                    array[j] = guardar;
                }
            }
        }
        return array;
    }

    static int[] ordenarMenor(int[] array) {
        int guardar;
        for (int i = 0; i < array.length; i++) {
            for (int j = i; j < array.length; j++) {
                if (array[i] > array[j]) {
                    guardar = array[i];
                    array[i] = array[j];
                    array[j] = guardar;
                }
            }
        }
        return array;
    }

    static int[] opera_tabla(int[] numUno, int[] numDos, char operación, int elementos) {
        int[] resultado = new int[elementos];
        switch (operación) {
            case 's':
                for (int i = 0; i < elementos; i++) {
                    resultado[i] = numUno[i] + numDos[i];
                }
                break;
            case 'r':
                for (int i = 0; i < elementos; i++) {
                    resultado[i] = numUno[i] - numDos[i];
                }
                break;
            case 'm':
                for (int i = 0; i < elementos; i++) {
                    resultado[i] = numUno[i] * numDos[i];
                }
                break;
            case 'd':
                for (int i = 0; i < elementos; i++) {
                    resultado[i] = numUno[i] / numDos[i];
                }
                break;
        }
        return resultado;
    }

    static void tablaPares(int[] num) {
        Scanner scanner = new Scanner(System.in);
        int contador = 0;
        for (int i = 0; i < num.length; i++) {
            int valor = scanner.nextInt();
            if (valor % 2 == 0) {
                num[i] = valor;
            }   else {
                ++contador;
            }
        }
        arrayPrint(num,0);
        System.out.println(contador);
    }

    static double distanciaPuntos(double x1, double y1, double x2, double y2) {
        double distancia = Math.sqrt(  Math.pow(x1-x2, 2) + Math.pow(y1-y2,2) );
        return distancia;
    }

    static int sumarImpar(int n) {
        int suma = 0;
        int contador = 0;
        int contadorImpares = 1;

        while (contador < n) {
            suma += contadorImpares;
            contadorImpares +=2;
            ++contador;
        }
        return suma;
    }

    static double potencia(double a, int n) {
        double potencia = 1;
        if (n == 0) return 1;
        for (int i = 0; i < n; i++) {
            potencia *= a;
        }
        return potencia;
    }

    static double potenciaR(double a, int n) {
        if (n == 0) return 1;
        return a * potenciaR(a, n-1);
    }

    static boolean esPrimo(int num) {
        boolean esPrimo = true;
        for (int i = 1; i <= num/2; i++) {
            if (num % i == 0 && i != 1) {
                esPrimo = false;
                return esPrimo;
            }
        }
        return esPrimo;
    }

    static boolean numAmigos(int numUno, int numDos) {
        int sumaUno = 0;
        int sumaDos = 0;
        for (int i = 1; i <= numUno/2; i++) {
            if (numUno % i == 0) {
                //System.out.println(i);
                sumaUno += i;
            }
        }
        for (int i = 1; i <= numDos/2; i++) {
            if (numDos % i == 0) {
                //System.out.println(i);
                sumaDos += i;
            }
        }
        System.out.println(sumaUno + " " + sumaDos);
        if (sumaUno == sumaDos) return true;
        else return false;
    }

    static int suma_matriz(int[] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            suma += matriz[i];
        }
        return suma;
    }

    static int mcm(int numUno, int numDos) {
        int start = numUno * numDos;
        int mcm = 1;
        for (int i = start; i >= numUno && i >= numDos; i--) {
            if (i % numUno == 0 && i % numDos == 0) {
                mcm = i;
            }
        }
        return mcm;
    }

    static int mcd(int numUno, int numDos) {
        int mcd = 1;
        for (int i = 1; (i <= numUno) && (i <= numDos); i++) {
            if (numUno % i == 0 && numDos % i == 0) {
                mcd = i;
            }
        }
        return mcd;
    }

    public static void arrayPrint(int[][][] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[0].length; j++) {
                for (int k = 0; k < nums[0][0].length; k++) {
                    System.out.print(nums[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public static void arrayPrint(int[][] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                System.out.print(nums[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void arrayPrint(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }

    public static void arrayPrint(int[] nums, int k) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == k) continue;
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }

    public static int factorial(int n) {
        if (n==0) return 1;
        else return n * factorial(n-1);
    }

    static void binario(int num) {
        int[] potencias = {1, 2, 4, 8, 16, 32, 64, 128};
        int[] numBinario = new int[8];
        int[] guardar;
        int util = num;

        for (int i = 7; i >= 0; i--) {
            guardar = binarioAyuda(potencias, num);
            arrayPrint(guardar);
            if (i == guardar[1] && guardar[0] != 0){
                numBinario[7-i] = 1;
                num -= guardar[0];
            }   else {
                numBinario[7-i] = 0;
            }
        }
        arrayPrint(numBinario);
    }

    static int[] binarioAyuda(int[] matriz, int num) {
        int mayorActual = 0;
        int indiceActual = 0;
        int[] ayuda = new int[2];
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i] <= num) {
                mayorActual = matriz[i];
                indiceActual = i;
            }
        }
        ayuda[0] = mayorActual;
        ayuda[1] = indiceActual;
        return ayuda;
    }

    static void binarioMenor(int num) {
        for (int i = 128; i > 0; i = i/2) {
            if ((num & i) != 0) System.out.print("1 ");
            else System.out.print("0 ");
        }
    }

}