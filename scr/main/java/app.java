import java.util.Scanner;

public class App {
    public static int opcio;
    int numJugadors;
    int posicionsFigures;
    int jugadorActual = 0;

    // Variables per guardar informació sobre peces i moviments
    String peca;
    String pecaOrigen;
    String pecaDesti;

    // Aquí es guarden les peces capturades durant la partida
    String pecesMenjadesBlanques = "";
    String pecesMenjadesNegres = "";

    int[] numFigures;
    String[] jugadors;

    // Tauler d'escacs (8x8)
    String[][] taulerEscacs;

    public static void main(String[] args) {
        App p = new App();
        p.principal();
    }

    public void principal() {
        Scanner scanner = new Scanner(System.in);

        // Menú principal del programa
        do {
            menuPrincipal(scanner);
            System.out.print("Escull una opcio: ");
            opcio = scanner.nextInt();

            if (opcio < 1 || opcio > 2) {
                System.out.println("Opcio incorrecta. Torna-ho a provar.");
            }

        } while (opcio < 1 || opcio > 2);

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

        // Control per assegurar que hi ha mínim 2 jugadors
        do {
            System.out.println("================= JUGADORS ==================");
            System.out.print("Introdueix el nombre de jugadors (2 per jugar): ");
            numJugadors = scanner.nextInt();

            if (numJugadors < 2) {
                System.out.println("Error: han de ser minim 2 jugadors.");
            }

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

        // Inicialitzem el tauler amb punts (caselles buides)
        for (int fila = 0; fila < 8; fila++) {
            for (int columna = 0; columna < 8; columna++) {
                taulerEscacs[fila][columna] = ".";
            }
        }

        // Col·loquem les peces inicials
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
            taulerEscacs[6][columna] = "P";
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

        // Bucle principal de la partida (torns)
        while (partidaActiva) {
            System.out.println("------------------------------------------");
            System.out.println("Torn del jugador " + (jugadorActual + 1) + ", " + jugadors[jugadorActual] + ".");
            scanner.nextLine();

            mostrarTaulerAmbFigures(numFigures);

            escacMatMenu();
            System.out.print("Escull una opcio : ");
            int mate = scanner.nextInt();

            // Si l'usuari diu que hi ha escac mat, acaba la partida
            if (mate == 1) {
                anunciarGuanyador(scanner, partidaActiva);
                novaPartida(scanner);
                return;
            }

            mostrarTaulerAmbFigures(numFigures);
            scanner.nextLine();

            System.out.print("Introdueix moviment (e2 e4): ");
            String moviment = scanner.nextLine();

            // Si el jugador escriu "Abandonar", perd la partida
            if (moviment.equalsIgnoreCase("Abandonar")) {
                jugadorAbandona(scanner, partidaActiva);
                novaPartida(scanner);
                return;
            }

            // Validem el moviment abans de moure cap peça
            if (movimentsValid(moviment, jugadorActual)) {
                System.out.println("Moviment correcte.");
                jugadorActual = (jugadorActual + 1) % numJugadors;

                mostrarPecesMenjades();

            } else {
                System.out.println("Moviment no vàlid. Torna-ho a provar.");
            }
        }
    }

    public void escacMatMenu() {
        System.out.println("Hi ha escac mat?");
        System.out.println("1. Si");
        System.out.println("2. No");
    }

    public void anunciarGuanyador(Scanner scanner, boolean partidaActiva) {
        int guanyador = (jugadorActual + 1) % numJugadors;
        System.out.println("ESCAC MAT!");
        System.out.println(jugadors[guanyador] + " HA GUANYAT!");

        // Aquesta variable no afecta al while perquè és una còpia
        partidaActiva = false;
    }

    public void jugadorAbandona(Scanner scanner, boolean partidaActiva) {
        int guanyador = (jugadorActual + 1) % numJugadors;
        System.out.println(jugadors[guanyador] + " HA GUANYAT PER ABANDONAR!");

        // Igual que a l'altre mètode, no canvia el bucle principal
        partidaActiva = false;
    }

    public void novaPartida(Scanner scanner) {
        int partida = 0;

        // Control d'errors perquè l'usuari introdueixi un número correcte
        do {
            menuNovaPartida();
            System.out.print("Que vols fer ara: ");
            try {
                partida = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Introdueix un numero valid.");
                scanner.nextLine();
                partida = 0;
            }

            if (partida < 1 || partida > 2) {
                System.out.println("Opcio incorrecta.");
            }

        } while (partida < 1 || partida > 2);

        switch (partida) {
            case 1:
                iniciemNovaPartida(scanner);
                break;

            case 2:
                System.out.println("Sortin de la partida...");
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
            System.out.print("Com vols començar la partida: ");
            try {
                opcio = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Introdueix un numero valid.");
                scanner.nextLine();
                opcio = 0;
            }

            if (opcio < 1 || opcio > 2) {
                System.out.println("Opcio incorrecta.");
            }

        } while (opcio < 1 || opcio > 2);

        switch (opcio) {
            case 1:
                crearJugadrosPartida(scanner);
                break;

            case 2:
                break;

            default:
                break;
        }

        // Reiniciem el tauler i comença la partida
        taulerDeJoc();
        tornDeJugadors(scanner);
    }

    public void menuiniciemNovaPartida() {
        System.out.println("=============== COM JUGUEM ================");
        System.out.println("1. Nous jugadors");
        System.out.println("2. Mateixos jugadors");
    }

    public boolean movimentsValid(String moviment, int jugadorActual) {

        // Comprovem que el format sigui correcte (exemple: e2 e4)
        if (moviment.length() != 5) {
            System.out.println("Error: format incorrecte. Exemple correcte: e2 e4");
            return false;
        }

        char columna1 = moviment.charAt(0);
        char fila1 = moviment.charAt(1);
        char espai = moviment.charAt(2);
        char columna2 = moviment.charAt(3);
        char fila2 = moviment.charAt(4);

        if (espai != ' ') {
            System.out.println("Error: falta l'espai entre posicions. Exemple: e2 e4");
            return false;
        }

        // Validem que les columnes estiguin entre a i h
        if (columna1 < 'a' || columna1 > 'h' || columna2 < 'a' || columna2 > 'h') {
            System.out.println("Error: columna incorrecta (ha de ser entre a i h).");
            return false;
        }

        // Validem que les files estiguin entre 1 i 8
        if (fila1 < '1' || fila1 > '8' || fila2 < '1' || fila2 > '8') {
            System.out.println("Error: fila incorrecta (ha de ser entre 1 i 8).");
            return false;
        }

        // Convertim les posicions a índexs del tauler
        int columnaOrigen = columna1 - 'a';
        int columnaDesti = columna2 - 'a';
        int filaOrigen = 8 - (fila1 - '0');
        int filaDesti = 8 - (fila2 - '0');

        // Comprovem que el jugador mogui una peça del seu color
        if (!controlColorTorns(filaOrigen, columnaOrigen, jugadorActual))
            return false;

        // Comprovem que hi hagi una peça a l'origen
        if (!comprovarPosicions(filaOrigen, columnaOrigen, filaDesti, columnaDesti))
            return false;

        // No es pot matar una peça del mateix color
        if (!noMatarPecaDelMateixColor(filaOrigen, columnaOrigen, filaDesti, columnaDesti))
            return false;

        // Si tot és correcte, es mou la peça
        mourePeca(filaOrigen, columnaOrigen, filaDesti, columnaDesti);
        return true;
    }

    public boolean controlColorTorns(int filaOrigen, int columnaOrigen, int jugadorActual) {

        char peça = taulerEscacs[filaOrigen][columnaOrigen].charAt(0);

        // Jugador 0 = blanques (majúscules), jugador 1 = negres (minúscules)
        if (jugadorActual == 0) {
            if (!Character.isUpperCase(peça)) {
                System.out.println("No pots moure una peça negra! És el torn de les blanques.");
                return false;
            }
        } else {
            if (!Character.isLowerCase(peça)) {
                System.out.println("No pots moure una peça blanca! És el torn de les negres.");
                return false;
            }
        }

        return true;
    }

    public boolean noMatarPecaDelMateixColor(int filaOrigen, int columnaOrigen, int filaDesti, int columnaDesti) {

        String pecaOrigen = taulerEscacs[filaOrigen][columnaOrigen];
        String pecaDesti = taulerEscacs[filaDesti][columnaDesti];

        if (!pecaDesti.equals(".")) {

            char o = pecaOrigen.charAt(0);
            char d = pecaDesti.charAt(0);

            if (Character.isUpperCase(o) && Character.isUpperCase(d)) {
                System.out.println("No pots matar una peça blanca!");
                return false;
            }

            if (Character.isLowerCase(o) && Character.isLowerCase(d)) {
                System.out.println("No pots matar una peça negra!");
                return false;
            }
        }

        return true;
    }

    public boolean comprovarPosicions(int filaOrigen, int colOrigen, int filaDesti, int colDesti) {

        // Si hi ha un punt ".", significa que no hi ha peça
        if (taulerEscacs[filaOrigen][colOrigen].equals(".")) {
            System.out.println("No hi ha cap peça a la posició d'origen.");
            return false;
        }

        return true;
    }

    public void mourePeca(int filaOrigen, int colOrigen, int filaDesti, int colDesti) {
        String pecaMatada = taulerEscacs[filaDesti][colDesti];

        // Si la casella destí no està buida, vol dir que s'ha capturat una peça
        if (!pecaMatada.equals(".")) {
            System.out.println("Has matat la peça: " + nomPeces(pecaMatada));

            if (Character.isUpperCase(pecaMatada.charAt(0))) {
                pecesMenjadesBlanques += pecaMatada + " ";
            } else {
                pecesMenjadesNegres += pecaMatada + " ";
            }
        }

        taulerEscacs[filaDesti][colDesti] = taulerEscacs[filaOrigen][colOrigen];
        taulerEscacs[filaOrigen][colOrigen] = ".";
        System.out.println("Peça moguda.");
    }

    public void mostrarPecesMenjades() {
        System.out.println("Peces menjades per les blanques: " + pecesMenjadesBlanques);
        System.out.println("Peces menjades per les negres: " + pecesMenjadesNegres);
    }

    public String nomPeces(String peca) {
        switch (peca) {
            case "P":
                return "Peó blanc";
            case "p":
                return "Peó negre";
            case "T":
                return "Torre blanca";
            case "t":
                return "Torre negra";
            case "C":
                return "Cavall blanc";
            case "c":
                return "Cavall negre";
            case "A":
                return "Alfil blanc";
            case "a":
                return "Alfil negre";
            case "Q":
                return "Reina blanca";
            case "q":
                return "Reina negra";
            case "K":
                return "Rei blanc";
            case "k":
                return "Rei negre";
            default:
                return "Peça desconeguda";
        }
    }
}
