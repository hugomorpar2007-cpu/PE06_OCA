import java.util.InputMismatchException;
import java.util.Scanner;

public class oca {
    public static void main(String[] args) {
        oca p = new oca();
        p.principal();
    }

    public void principal() {

        int menu = 0;
        int jugadors = 0;

        // Jugador1 Variables
        String jugador1 = "";
        int casillajugador1 = 0;

        // Jugador2 Variables
        String jugador2 = "";
        int casillajugador2 = 0;

        // Jugador3 Variables
        String jugador3 = "";
        int casillajugador3 = 0;

        // Jugador4 Variables
        String jugador4 = "";
        int casillajugador4 = 0;

        Scanner escaner = new Scanner(System.in);
        // Selecio Jugadors i noms
        try {
            do {
                System.out.println("Cuants jugadors jugaran?");
                System.out.println("2, 3 o 4");
                jugadors = escaner.nextInt();
                switch (jugadors) {
                    case 2:
                        // jugador1
                        System.out.println("Introduiex el nom del primer jugador: ");
                        jugador1 = escaner.next();
                        // jugador2
                        System.out.println("Introduiex el nom del segon jugador: ");
                        jugador2 = escaner.next();
                        break;

                    case 3:
                        // jugador1
                        System.out.println("Introduiex el nom del primer jugador: ");
                        jugador1 = escaner.next();
                        // jugador2
                        System.out.println("Introduiex el nom del segon jugador: ");
                        jugador2 = escaner.next();
                        // jugador3
                        System.out.println("Introduiex el nom del tercer jugador: ");
                        jugador3 = escaner.next();
                        break;
                    case 4:
                        // jugador1
                        System.out.println("Introduiex el nom del primer jugador: ");
                        jugador1 = escaner.next();
                        // jugador2
                        System.out.println("Introduiex el nom del segon jugador: ");
                        jugador2 = escaner.next();
                        // jugador3
                        System.out.println("Introduiex el nom del tercer jugador: ");
                        jugador3 = escaner.next();
                        // jugador4
                        System.out.println("Introduiex el nom del quart jugador: ");
                        jugador4 = escaner.next();
                        break;

                    default:
                        System.out.println("\n Valor incorrecte");
                        break;
                }
            } while (jugadors != 2 && jugadors != 3 && jugadors != 4);
        } catch (InputMismatchException e) {
            System.out.println("Error");
        }

        // crear array per nombre de jugadors
        String[] ordre;
        if (jugadors == 2) {
            ordre = new String[] { jugador1, jugador2 };
        } else if (jugadors == 3) {
            ordre = new String[] { jugador1, jugador2, jugador3 };
        } else {
            ordre = new String[] { jugador1, jugador2, jugador3, jugador4 };
        }

        // assignar l'ordre automatic
        for (int i = 0; i < ordre.length; i++) {
            int azar = (int) (Math.random() * ordre.length);
            String temp = ordre[i];
            ordre[i] = ordre[azar];
            ordre[azar] = temp;
        }

        // mostrar l'ordre de com es comença
        System.out.println("\n--- ORDRE DE JOC ---\n");
        for (int i = 0; i < ordre.length; i++) {
            System.out.println("Torn " + (i + 1) + ":\t" + ordre[i]);
        }

        // inici de partida
        boolean algúHaGuanyat = false;
        escaner.nextLine(); // netegem el buffer

        while (!algúHaGuanyat) {
            //cada jugador tira una vegada
            for (int i = 0; i < ordre.length; i++) {
                String jugadorActual = ordre[i];

                System.out.println("\n>>> TORN DE: " + jugadorActual + " (Prem ENTER per tirar)");
                escaner.nextLine();

                int totalDaus = llençardaus();

                
                if (jugadorActual.equals(jugador1)) {
                    casillajugador1 += totalDaus;
                    casillajugador1 = oca(casillajugador1); 
                    System.out.println(jugador1 + " ara està a la casella " + casillajugador1);
                    if (casillajugador1 >= 63) { algúHaGuanyat = true; break; }

                } else if (jugadorActual.equals(jugador2)) {
                    casillajugador2 += totalDaus;
                    casillajugador2 = oca(casillajugador2);
                    System.out.println(jugador2 + " ara està a la casella " + casillajugador2);
                    if (casillajugador2 >= 63) { algúHaGuanyat = true; break; }

                } else if (jugadorActual.equals(jugador3)) {
                    casillajugador3 += totalDaus;
                    casillajugador3 = oca(casillajugador3);
                    System.out.println(jugador3 + " ara està a la casella " + casillajugador3);
                    if (casillajugador3 >= 63) { algúHaGuanyat = true; break; }
                    
                } else if (jugadorActual.equals(jugador4)) {
                    casillajugador4 += totalDaus;
                    casillajugador4 = oca(casillajugador4);
                    System.out.println(jugador4 + " ara està a la casella " + casillajugador4);
                    if (casillajugador4 >= 63) { algúHaGuanyat = true; break; }
                    
                }
            }
        }
        System.out.println("\n¡FELICITATS! La partida ha acabat.");

    }

    public int llençardaus() {
        // agafem dos numeros randoms del 1 al 6 de cada dau i els sumem
        int dau1 = (int) (Math.random() * 6) + 1;
        int dau2 = (int) (Math.random() * 6) + 1;

        int total = dau1 + dau2;

        System.out.println("Has tret un " + dau1 + " i un " + dau2 + " (Total: " + total + ")");

        return total;
    }

    public int oca(int casillaActual) {

        switch (casillaActual) {
            // --- CASILLAS DE OCA ---
            case 5:
                System.out.println("D'oca a oca... saltes a la 9!");
                return 9;
            case 9:
                System.out.println("D'oca a oca... saltes a la 14!");
                return 14;
            case 14:
                System.out.println("D'oca a oca... saltes a la 18!");
                return 18;
            case 18:
                System.out.println("D'oca a oca... saltes a la 23!");
                return 23;
            case 23:
                System.out.println("D'oca a oca... saltes a la 27!");
                return 27;
            case 27:
                System.out.println("D'oca a oca... saltes a la 32!");
                return 32;
            case 32:
                System.out.println("D'oca a oca... saltes a la 36!");
                return 36;
            case 36:
                System.out.println("D'oca a oca... saltes a la 41!");
                return 41;
            case 41:
                System.out.println("D'oca a oca... saltes a la 45!");
                return 45;
            case 45:
                System.out.println("D'oca a oca... saltes a la 50!");
                return 50;
            case 50:
                System.out.println("D'oca a oca... saltes a la 54!");
                return 54;
            case 54:
                System.out.println("D'oca a oca... saltes a la 59!");
                return 59;
            case 59:
                System.out.println("D'oca a oca... saltes a la 54!");
                return 54;

            // Pont
            case 6:
                System.out.println("De pont a pont... saltes a la 12!");
                return 12;
            case 12:
                System.out.println("De pont a pont... saltes a la 6!");
                return 6;

            // Fonda

            //Daus 3-6

            // Laberint
            case 42:
                System.out.println("Es torna a la casella 39");
                return 39;

            // Presó


            // Mort
            case 58:
                System.out.println("MORT! Tornes a l'inici.");
                return 0;

            //Jardi Fi
            case 63:
                System.out.println("Has guanyat!!!!");
                return 63;

            default:
                return casillaActual;
        }
    }
}
