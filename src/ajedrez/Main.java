package ajedrez;

public class Main {
    public static void main(String[] args) {
        Ajedrez.asignarTablero(Test.tablero2);
        if (Ajedrez.reyAmenazado()) {
            System.out.println("Rey amenazado");
        }
    }
}
