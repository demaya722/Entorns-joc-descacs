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
            System.out.println("================= JUGADORS ==================");
            System.out.print("Introdueix el nombre de jugadors (2 per jugar): ");
            numJugadors = scanner.nextInt();
        } while (numJugadors < 2);

        scanner.nextLine();
        jugadors = new String[numJugadors];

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
        System.out.println("=============== TAULER DE JOC ===============");

        taulerEscacs = new String[8][8];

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

        while (partidaActiva) {
            System.out.println("------------------------------------------");
            System.out.println("Torn del jugador " + (jugadorActual + 1) + ", " + jugadors[jugadorActual] + ".");
            scanner.nextLine();

            mostrarTaulerAmbFigures(numFigures);

            escacMatMenu();
            System.out.print("Escull una opcio : ");
            int mate = scanner.nextInt();

            if (mate == 1) {
                int guanyador = (jugadorActual + 1) % numJugadors;
                System.out.println("ESCAC MAT!");
                System.out.println(jugadors[guanyador] + " HA GUANYAT!");
                partidaActiva = false;
                novaPartida(scanner);
                return;

            }

            mostrarTaulerAmbFigures(numFigures);
            scanner.nextLine();

            System.out.print("Introdueix moviment (e2 e4): ");
            String moviment = scanner.nextLine();

            if (movimentsValid(moviment)) {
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

    public void novaPartida(Scanner scanner) {
        int partida = 0;

        do {
            menuNovaPartida();
            System.out.print("Que vols fer ara: ");
            partida = scanner.nextInt();
        } while (partida > 3);
        switch (partida) {
            case 1:
                iniciemNovaPartida(scanner);
                break;

            case 2:
                System.out.println("Sortin...");
                break;

            default:
                break;
        }

    }

    public void menuNovaPartida() {
        System.out.println("=============== NOVA PARTIDA ================");
        System.out.println("1. Nova partida");
        System.out.println("2. Sortir");
    }

    public void iniciemNovaPartida(Scanner scanner) {
        int opcio = 0;
        do {
            menuiniciemNovaPartida();
            System.out.println("Com vols començar la partida: ");
            opcio = scanner.nextInt();
        } while (opcio > 3);
        switch (opcio) {
            case 1:
                crearJugadrosPartida(scanner);
                break;
            case 2:
                tornDeJugadors(scanner);
                break;

            default:
                break;
        }

        taulerDeJoc();
        tornDeJugadors(scanner);

    }

    public void menuiniciemNovaPartida() {
        System.out.println("=============== COM JUGUEM ================");
        System.out.println("1. Nous jugadors");
        System.out.println("2. Mateixos jugadors");
    }

    public boolean movimentsValid(String moviment) {
        // Demanem que el moviment tingui 5 caracters, sino no sera valid
        if (moviment.length() != 5)
            return false;

        // Separem els diferents caracters entre files i columnes
        char columna1 = moviment.charAt(0);
        char fila1 = moviment.charAt(1);
        char espai = moviment.charAt(2);
        char columna2 = moviment.charAt(3);
        char fila2 = moviment.charAt(4);

        if (espai != ' ')
            return false;

        // Comprovem que les columnes i files siguin valides
        if (columna1 < 'a' || columna1 > 'h')
            return false;
        if (columna2 < 'a' || columna2 > 'h')
            return false;

        if (fila1 < '1' || fila1 > '8')
            return false;
        if (fila2 < '1' || fila2 > '8')
            return false;

        // Convertim la columna d'origen (lletra) a un número
        int columnaOrigen = 0;
        if (columna1 == 'a')
            columnaOrigen = 0;
        if (columna1 == 'b')
            columnaOrigen = 1;
        if (columna1 == 'c')
            columnaOrigen = 2;
        if (columna1 == 'd')
            columnaOrigen = 3;
        if (columna1 == 'e')
            columnaOrigen = 4;
        if (columna1 == 'f')
            columnaOrigen = 5;
        if (columna1 == 'g')
            columnaOrigen = 6;
        if (columna1 == 'h')
            columnaOrigen = 7;

        int columnaDesti = 0;
        if (columna2 == 'a')
            columnaDesti = 0;
        if (columna2 == 'b')
            columnaDesti = 1;
        if (columna2 == 'c')
            columnaDesti = 2;
        if (columna2 == 'd')
            columnaDesti = 3;
        if (columna2 == 'e')
            columnaDesti = 4;
        if (columna2 == 'f')
            columnaDesti = 5;
        if (columna2 == 'g')
            columnaDesti = 6;
        if (columna2 == 'h')
            columnaDesti = 7;

        // Convertim la fila d'origen i fila desti
        // El tauler està al revés a l'array, per això la fila 8 és la 0
        int filaOrigen = 0;
        if (fila1 == '1')
            filaOrigen = 7;
        if (fila1 == '2')
            filaOrigen = 6;
        if (fila1 == '3')
            filaOrigen = 5;
        if (fila1 == '4')
            filaOrigen = 4;
        if (fila1 == '5')
            filaOrigen = 3;
        if (fila1 == '6')
            filaOrigen = 2;
        if (fila1 == '7')
            filaOrigen = 1;
        if (fila1 == '8')
            filaOrigen = 0;

        int filaDesti = 0;
        if (fila2 == '1')
            filaDesti = 7;
        if (fila2 == '2')
            filaDesti = 6;
        if (fila2 == '3')
            filaDesti = 5;
        if (fila2 == '4')
            filaDesti = 4;
        if (fila2 == '5')
            filaDesti = 3;
        if (fila2 == '6')
            filaDesti = 2;
        if (fila2 == '7')
            filaDesti = 1;
        if (fila2 == '8')
            filaDesti = 0;

        if (!comprovarPosicions(filaOrigen, columnaOrigen, filaDesti, columnaDesti)) {
            return false;
        }

        mourePeca(filaOrigen, columnaOrigen, filaDesti, columnaDesti);
        return true;
    }

    public boolean comprovarPosicions(int filaOrigen, int colOrigen, int filaDesti, int colDesti) {
        if (taulerEscacs[filaOrigen][colOrigen].equals(".")) {
            System.out.println("No hi ha cap peça a la posició d'origen.");
            return false;
        }
        return true;
    }

    public void mourePeca(int filaOrigen, int colOrigen, int filaDesti, int colDesti) {
        taulerEscacs[filaDesti][colDesti] = taulerEscacs[filaOrigen][colOrigen];
        taulerEscacs[filaOrigen][colOrigen] = ".";
        System.out.println("Peça moguda.");
    }
}
