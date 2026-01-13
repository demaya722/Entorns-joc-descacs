import java.util.Scanner;

public class app {
    public static int opcio;

    int numJugadors;
    String[] jugadors;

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

        } while (opcio > 2);

        switch (opcio) {
            case 1:
                jocEscacs(scanner);

                break;

            case 2:
                sortir(scanner);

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
        for (int i = 0; i < jugadors.length; i++) {
            System.out.println("Jugador " + (i + 1) + ": " + jugadors[i]);
        }
        System.out.println();
    }

    public void sortir(Scanner scanner) {

    }

}