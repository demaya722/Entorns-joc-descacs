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
        tornDeJugadors(scanner);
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

        figures();

        mostrarTaulerAmbFigures(numFigures);

    }

    public void figures() {
        // Negres
        taulerEscacs[0] = new String[] { "t", "c", "a", "q", "k", "a", "c", "t" };
        for (int columna = 0; columna < 8; columna++) {
            taulerEscacs[1][columna] = "p";
        }

        // Blanques
        taulerEscacs[7] = new String[] { "T", "C", "A", "Q", "K", "A", "C", "T" };
        for (int columna = 0; columna < 8; columna++) {
            taulerEscacs[6][columna] = "p";
        }
    }

    public void mostrarTaulerAmbFigures(int[] numFigures) {

        
        System.out.println("    a b c d e f g h");
        System.out.println("  -----------------");

        for (int fila = 0; fila < 8; fila++) {

            System.out.print((8 - fila) + " | ");

            for (int col = 0; col < 8; col++) {
                System.out.print(taulerEscacs[fila][col] + " ");
            }

            System.out.println();
        }
    }

    public void tornDeJugadors(Scanner scanner) {
        boolean partidaActiva = true;
        int jugadorActual = 0;

        System.out.println();

        while (partidaActiva) {
            System.out.println("------------------------------------------");
            System.out.println("Torn del jugador " + (jugadorActual + 1) + ", " + jugadors[jugadorActual] + ".");
            scanner.nextLine();

            escacMatMenu();
            System.out.print("Escull una opcio: ");
            int mate = scanner.nextInt();

            if (mate == 1) {
                int guanyador = (jugadorActual + 1) % numJugadors;
                System.out.println("ESCAC MAT!");
                System.out.println(jugadors[guanyador] + " HA GUANYAT!");
                partidaActiva = false;
                continue;
            }

            System.out.println();

            mostrarTaulerAmbFigures(numFigures);

            System.out.println();

            scanner.nextLine();

            System.out.print("Introdueix moviment: ");
            String moviment = scanner.nextLine();

            if (movimentValid(moviment)) {
                System.out.println("Moviment correcte.");
                jugadorActual = (jugadorActual + 1) % numJugadors;
            } else {
                System.out.println("Format incorrecte. Torna-ho a provar.");
            }

        }

    }

    public void escacMatMenu() {
        System.out.println("Hi ha escac mat?");
        System.out.println("1. Si");
        System.out.println("2. No");
    }

    public boolean movimentValid(String moviment) {
        if (moviment.length() != 5)
            return false;

        char columna1 = moviment.charAt(0);
        char fila1 = moviment.charAt(1);
        char espai = moviment.charAt(2);
        char columna2 = moviment.charAt(3);
        char fila2 = moviment.charAt(4);

        if (espai != ' ')
            return false;

        if (columna1 < 'a' || columna1 > 'h')
            return false;
        if (columna2 < 'a' || columna2 > 'h')
            return false;

        if (fila1 < '1' || fila1 > '8')
            return false;
        if (fila2 < '1' || fila2 > '8')
            return false;

        return true;
    }

}
