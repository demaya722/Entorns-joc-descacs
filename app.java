import java.util.Scanner;

public class app {
    public static int opcio;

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
                inicarJocEScacs();

                break;

            case 2:
                sortir();

            default:
                break;
        }

    }

    public void menuPrincipal(Scanner scanner) {
        System.out.println("====== MENU ======");
        System.out.println("1. Iniciar joc");
        System.out.println("2. Sortir");

    }

    public void inicarJocEScacs() {
            System.out.println("funciona");
    }

    public void sortir() {

    }

}