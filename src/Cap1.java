import java.util.Scanner;
public class Cap1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int día, mes, año;
        int día2, mes2, año2;
        int día3, mes3, año3;
        String fecha_correcta = "Fecha correcta";

        System.out.print("Ingrese el año: ");
        año = scanner.nextInt();
        System.out.print("Ingrese el mes: ");
        mes = scanner.nextInt();
        System.out.print("Ingrese el día:");
        día = scanner.nextInt();

        día2 = día;
        mes2 = mes;
        año2 = año;

        if (año != 0) {
            if ( (mes>0) && (mes<13) ) {
                switch (mes){
                    case 1:
                    case 3:
                    case 5:
                    case 7:
                    case 8:
                    case 10:
                    case 12:
                        if ( (día>0) && (día<32)) {
                            System.out.println(fecha_correcta);
                            if ( (día==31) && (mes==12)) {
                                día2 = 1;
                                mes2 = 1;
                                ++año2;
                            }   else if (día==31){
                                día2 = 1;
                                ++mes2;
                            }   else {
                                ++día2;
                            }
                        }   else {
                            System.out.println("Día incorrecto.");
                        }
                        break;
                    case 2:
                        if ( (día>0) && (día<29)) {
                            System.out.println(fecha_correcta);
                            if ( día==28 ) {
                                día2 = 1;
                                ++mes2;
                            }   else {
                                ++día2;
                            }
                        }   else {
                            System.out.println("Día incorrecto.");
                        }
                        break;
                    case 4:
                    case 6:
                    case 9:
                    case 11:
                        if ( (día>0) && (día<31)) {
                            System.out.println(fecha_correcta);
                            if (día==30) {
                                día2 = 1;
                                ++mes2;
                            }   else {
                                ++día2;
                            }
                        }   else {
                            System.out.println("Día incorrecto.");
                        }
                        break;
                }
            }   else {
                System.out.println("Mes incorrecto");
            }
        }   else {
            System.out.println("Año incorrecto.");
        }
        System.out.println("Nueva: " + día2 + "/" + mes2 + "/" + año2);

        /* HORA
        int hora, minutos, segundos;
        int hora2, minutos2, segundos2;
        System.out.print("Ingrese la hora: ");
        hora = scanner.nextInt();
        System.out.print("Ingrese los minutos: ");
        minutos = scanner.nextInt();
        System.out.print("Ingrese los segundos: ");
        segundos = scanner.nextInt();

        hora2 = hora;
        minutos2 = minutos;
        segundos2 = segundos;

        if ( hora>=0 && hora<24) {
            if ( minutos>=0 && minutos<60 ) {
                if ( segundos>=0 && segundos<60 ) {
                    System.out.println("Hora correcta.");
                }   else {
                    System.out.println("Segundo incorrecto.");
                }
            }   else {
                System.out.println("Minuto incorrecto.");
            }
        }   else {
            System.out.println("Hora incorrecta.");
        }

        ++segundos2;
        if (segundos2 == 60) {
            segundos2 = 0;
            ++minutos2;
            if (minutos2 == 60) {
                minutos2 = 0;
                ++hora2;
                if (hora2 == 24) {
                    hora2 = 0;
                }
            }
        }

        System.out.println("Son las " + hora + ":" + minutos + ":" + segundos);
        System.out.println("Nueva hora " + hora2 + ":" + minutos2 + ":" + segundos2);
         */
    }
}
