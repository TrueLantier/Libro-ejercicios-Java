import java.util.Scanner;

public class Cap2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int[] tabla = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        int index_nums = 0;
        int index_tabla = 0;
        System.out.print("Cuántos números quiere ingresar: ");
        int ingresos = scanner.nextInt(); // 2
        int[] pos = new int[ingresos];
        int[] nums = new int[ingresos];
        for (int i=0; i<ingresos; i++) {
            System.out.print("Diga que posición quiere: ");
            pos[i] = scanner.nextInt();
            System.out.print("Diga el número: ");
            nums[i] = scanner.nextInt();
        }

        int[] new_tabla = new int[tabla.length + ingresos];
        for (int i = 0; i < new_tabla.length; i++) {

            if (index_nums<ingresos) {
                if (i == pos[index_nums]) {
                    new_tabla[i] = nums[index_nums];
                    index_nums++;
                }   else {
                    new_tabla[i] = tabla[index_tabla];
                    index_tabla++;
                }
            }   else {
                new_tabla[i] = tabla[index_tabla];
                index_tabla++;
            }
            System.out.print(new_tabla[i] + " ");
        }

        scanner.close();
    }
}
