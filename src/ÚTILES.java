import javax.naming.BinaryRefAddr;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ÚTILES {
    public static void main(String[] args) {

        /* MATRICES
        int[] números = new int[5] ;
        System.out.println(Arrays.toString(números));
        System.out.println(números.length);
        números[0] = 7;
        números[3] = 5;
        Arrays.sort(números);
        System.out.println(Arrays.toString(números));
        int[][] matriz1 = {{0,1}, {2,3}};
        int[][] matriz2 = new int[3][2];
        matriz2[0][1] = 100;
        System.out.println(Arrays.deepToString(matriz1));
        System.out.println(Arrays.deepToString(matriz2));
        float num  = 15.5F;
        int num1 = 1 ;
        String angel = "This is a String example";
        int largo = angel.length() ;

        STRINGS
        String angel1 = angel.replace("This", "That") ;
        String malo = "    esto es un String malo   " ;
        String angel2 = "Probar \"otras\" cosas para los String. Será útil." ;
        String angel3 = "C:\\ Probar \"otras\" cosas para los String. Será útil." ;
        final String empresa = "Hola Mundo Limited"; // FIJO
        // Se pueden usar los \n y \t para nueva línea y tabulación respectivamente.
        System.out.println(largo);
        System.out.println(angel1);
        System.out.print(angel.endsWith("ample") + ". ");
        System.out.print(angel1.startsWith("Tha") + ". ");
        System.out.print(angel1.contains("trin") + ". ");
        System.out.print(angel1.indexOf(" a ") + ". ");
        System.out.print(angel1.toLowerCase() + ". ");
        System.out.println(angel1.toUpperCase());
        System.out.println(malo.trim());
        System.out.println(angel2);
        System.out.println(angel3);

        //TIPOS DE PARSEO
        byte a = 1;
        int b = 15;
        int c = a + b;
        System.out.println(c);
        double d = 15.015;
        int e = (int) (b + d);
        String f = "1.1";
        double g = b + Double.parseDouble(f);
        System.out.println(e);
        System.out.println(g);*/
        /**
         *
         */
        /*
        Trabajo con números
        System.out.print(Math.abs(-15) + " ");
        System.out.print(Math.ceil(10.00001) + " ");
        System.out.print(Math.floor(10.99999) + " ");
        System.out.print(Math.max(15,25) + " ");
        System.out.print(Math.min(15,25) + " ");
        System.out.print(Math.round(15.5) + " ");
        double random = Math.random();
        System.out.println(random);
        System.out.println(random * 100);
        System.out.println((int) (random * 100)); // O poner Math.round()
        */

        /* Cosas
        Locale locale = Locale.forLanguageTag("es-CL");
        NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
        String resultado = numberFormat.format(1099.90);
        System.out.println(resultado);
        NumberFormat porcentaje = NumberFormat.getPercentInstance();
        System.out.println(porcentaje.format(0.15));
         */

        /*
        Scanner scanner = new Scanner(System.in);
        //String valor = scanner.next(); Divide las cosas por tokens. En la entrada "Hola Mundo" el out es: "Hola"
        //String valor = scanner.nextLine(); Devuelve todo lo que el usuario pone.
        System.out.print("Por favor ingrese el primer número: ");
        int num1 = scanner.nextInt();
        System.out.print("Por favor ingrese el segundo número: ");
        int num2 = scanner.nextInt();
        int resultado = num1 + num2;
        System.out.println("El resultado de la suma es: " + resultado);*/

        //var x = "Hola Mundo";

        /*
        int edad = 19;
        String mensaje = edad > 17 ? "Puede votar" : "No puede votar";
        System.out.println(mensaje);
        */

        /*String[] personajes = {"Goku", "Vegeta", "Gojan"}; // for each*
        for (String person: personajes) {
            System.out.println(person);
        }*/

        /*while (true){
            String entrada = "";
            System.out.println("Ingresa una opción: \n" +
                    "1. Calculadora\n" +
                    "2. Hackear la NASA\n" +
                    "3. Salir");
            Scanner scanner = new Scanner(System.in);
            int num = scanner.nextInt();
            if (num == 1){
                System.out.print("Ingrese el primer número: ");
                int num1 = scanner.nextInt();
                System.out.print("Ingrese el segundo número: ");
                int num2 = scanner.nextInt();
                System.out.println("El resultado de la suma es: " + (num1 + num2));
            } else if (num == 2) {
                System.out.println("Hackeando la NASA...");
                for (int i = 1; i <= 5; i++) {
                    for (int j = 1; j <= i; j++) {
                        System.out.print("#");
                    }
                    System.out.println("");
                }
                System.out.println("Has hackeado la NASA.");
            } else if (num == 3) {
                break;
            }
        }*/
        /*miMétodo("Angel",23);
        miMétodo("Eduardo",25);
        int resultado = suma(12,13);
        int resultado2 = suma(100,50,25);
        System.out.println(resultado);
        String texto = suma();
        System.out.println(texto);*/
        int[] vector = new int[]{1,2,3};
        System.out.println(vector[0]);
    }
}