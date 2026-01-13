import java.util.Scanner;

public class app {
    public static int opcio;
    int numJugadors;
    int posicionsFigures;

    int[] numFigures;
    String[] jugadors;

    String[][] taulerEscacs;

    public static void main(String[] args) {
        app p = new app();
        p.principal();
    }

    public void principal() {
        Scanner scanner = new Scanner(System.in);

        do {
            menuPrincipal(scanner);
            System.out.print("Escull una opcio: ");
            opcio = scanner.nextInt();

        } while (opcio > 3);

        switch (opcio) {
            case 1:
                jocEscacs(scanner);

                break;

            case 2:
                System.out.println("Sortint del programa...");
                break;

            default:
                System.out.println("Numero incorrecte");
                break;
        }
        scanner.close();

    }

    public void menuPrincipal(Scanner scanner) {
        System.out.println("====== MENU ======");
        System.out.println("1. Iniciar joc");
        System.out.println("2. Sortir");

    }

    public void jocEscacs(Scanner scanner) {
        System.out.println();

        crearJugadrosPartida(scanner);
        mostrarJugadors(jugadors);
        taulerDeJoc();
    }

    public void crearJugadrosPartida(Scanner scanner) {
        do {
            System.out.println("============ JUGADORS ============");
            System.out.print("Introdueix el nombre de jugadors (2 per jugar): ");
            numJugadors = scanner.nextInt();

        } while (numJugadors < 2);
        scanner.nextLine();
        jugadors = new String[numJugadors];

        // Demanem els noms dels jugadors
        for (int nom = 0; nom < numJugadors; nom++) {
            System.out.print("Nom del jugador " + (nom + 1) + ": ");
            jugadors[nom] = scanner.nextLine();
        }
        System.out.println();

    }

    public void mostrarJugadors(String[] jugadors) {
        System.out.println("============ JUGADORS REGISTRATS ============");
        for (int nom = 0; nom < jugadors.length; nom++) {
            System.out.println("Jugador " + (nom + 1) + ": " + jugadors[nom]);
        }
        System.out.println();
    }

    public void taulerDeJoc() {
        System.out.println("============ TAULER DE JOC ============");

        taulerEscacs = new String[8][8];

        // Tauler
        for (int fila = 0; fila < 8; fila++) {
            for (int columna = 0; columna < 8; columna++) {
                taulerEscacs[fila][columna] = ".";
            }
        }

        // Fugures negres
        taulerEscacs[0] = new String[] { "t", "c", "a", "q", "k", "a", "c", "t" };
        for (int columna = 0; columna < 8; columna++) {
            taulerEscacs[1][columna] = "p";
        }

        // Figures blanques
        taulerEscacs[7] = new String[] { "t", "c", "a", "q", "k", "a", "c", "t" };
        for (int columna = 0; columna < 8; columna++) {
            taulerEscacs[6][columna] = "p";
        }

        mostrarTauler(numFigures);

    }

    public void mostrarTauler(int[] numFigures) {
        for (int fila = 0; fila < 8; fila++) {
            for (int col = 0; col < 8; col++) {
                System.out.print(taulerEscacs[fila][col] + " ");
            }
            System.out.println();
        }

    }

}