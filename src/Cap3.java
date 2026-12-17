import java.util.Scanner;

public class Cap3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[][] participantes = new String[10][5];
        String opción;
        int contador_p = 0;
        int contador_c = 0;
        int mayor_marca = 0;
        uno: while (true) {
            System.out.println("\nSeleccione una opción: ");
            System.out.println("1. Inscribir un nuevo participante." +
                    "\n2. Mostrar listado de datos." +
                    "\n3. Mostrar listado por marcas." +
                    "\n4. Finalizar el programa.");
            opción = scanner.nextLine();

            switch (opción) {
                case "1":
                    if (contador_p == 10) {
                        System.out.println("Datos llenos");
                        break;
                    }
                    participantes[contador_p][contador_c] = String.valueOf(contador_c+1);
                    ++contador_c;
                    System.out.print("Escriba el nombre: ");
                    participantes[contador_p][contador_c] = scanner.nextLine();
                    ++contador_c;
                    System.out.print("Escriba mejor marca del 2000 en cm: ");
                    participantes[contador_p][contador_c] = scanner.nextLine();
                    ++contador_c;
                    System.out.print("Escriba mejor marca del 2001 en cm: ");
                    participantes[contador_p][contador_c] = scanner.nextLine();
                    ++contador_c;
                    System.out.print("Escriba mejor marca del 2002 en cm: ");
                    participantes[contador_p][contador_c] = scanner.nextLine();
                    contador_c = 0;
                    ++contador_p;
                    break;
                case "2":
                    System.out.println("Listado:");
                    for (int i = 0; i < 10; i++) {
                        if (participantes[0][0] == null) {
                            System.out.println("No hay datos todavía.");
                            break;
                        }   else if (participantes[i][0] == null) {
                            break;
                        }
                        System.out.println("Número " + participantes[i][0] + " Nombre: " + participantes[i][1]);
                    }
                    break;
                case "3":
                    System.out.println("Listado de marcas del 2002:");
                    for (int i = 0; i < 10; i++) {
                        if (participantes[0][0] == null) {
                            System.out.println("No hay datos todavía.");
                            break;
                        } else if (participantes[i][0] == null) {
                            break;
                        }
                        for (int j = 0; j < 10; j++) {
                            if (mayor_marca < Integer.parseInt(participantes[j][4])) {
                                mayor_marca = Integer.parseInt(participantes[j][4]);
                            }
                        }
                    }

                    break;
                case "4":
                    break uno;
                default:
                    System.out.println("Entrada incorrecta. Intente otra vez.");
            }

        }

        scanner.close();
        /*
         int[][] tabla = new int[4][4];
        int a;
        int b;
        int contador = 1;
        boolean esSimétrica = true;

        uno: for (int i = 0; i < 3; i++) {
            a = i + 1;
            b = i + 1;
            for (int j = contador; j < 4; j++) {
                if ( tabla[i][a] != tabla[b][i] ) {
                    esSimétrica = false;
                    break uno;
                }
                ++a;
                ++b;
            }
            ++contador;
        }

        if (!esSimétrica) {
            System.out.println("No es simétrica.");
        }   else {
            System.out.println("Es simétrica.");
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(tabla[i][j]);
            }
            System.out.println();
        }

         */
    }
}
