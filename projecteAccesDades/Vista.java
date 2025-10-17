
import java.util.Scanner;

public class Vista {
    public String demanaNom() {
        System.out.print("Nom: ");
        return sc.next();
    }
    private Scanner sc = new Scanner(System.in);

    public String[] demanaLogin() {
        System.out.print("Usuari: ");
        String user = sc.next();
        System.out.print("Contrasenya: ");
        String pass = sc.next();
        return new String[]{user, pass};
    }

    public String[] demanaRegister() {
        System.out.print("Nom: ");
        String name = sc.next();
        System.out.print("Usuari: ");
        String user = sc.next();
        System.out.print("Contrasenya: ");
        String pass = sc.next();
        return new String[]{name, user, pass};
    }

    public void mostraMissatge(String msg) {
        System.out.println(msg);
    }

    public int mostrarMenuPostLogin() {
        System.out.println("\n--- MENÚ ---");
            System.out.println("1. Afegir paraules");
            System.out.println("2. Jugar");
            System.out.println("3. Afegir admin");
            System.out.println("0. Sortir");
        return sc.nextInt();
    }

    public void mostraParaules(java.util.List<String> paraules) {
        System.out.println("Paraules actuals:");
        for (String p : paraules) System.out.println(p);
    }

    public String demanaParaula() {
        System.out.print("Nova paraula: ");
        return sc.next();
    }

    public void mostraEstatJoc(char[] estat, int intents, java.util.Set<Character> usades) {
        System.out.print("Paraula: ");
        for (char c : estat) System.out.print(c);
        System.out.println("  Intents: " + intents);
        System.out.print("Lletres usades: ");
        for (char c : usades) System.out.print(c + " ");
        System.out.println();
    }

    public char demanaLletra(java.util.Set<Character> usades) {
        while (true) {
            System.out.print("Lletra: ");
            String input = sc.next();
            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Introdueix una sola lletra!");
                continue;
            }
            char lletra = input.charAt(0);
            if (usades.contains(lletra)) {
                System.out.println("Ja has provat aquesta lletra!");
                continue;
            }
            return lletra;
        }
    }
    public void mostrarPenjat(int errors) {
        String[] penjat = new String[] {
            "  +--+\n  |  |\n     |\n     |\n     |\n     |\n=====" ,
            "  +--+\n  |  |\n  O  |\n     |\n     |\n     |\n=====" ,
            "  +--+\n  |  |\n  O  |\n  |  |\n     |\n     |\n=====" ,
            "  +--+\n  |  |\n  O  |\n /|  |\n     |\n     |\n=====" ,
            "  +--+\n  |  |\n  O  |\n /|\\ |\n     |\n     |\n=====" ,
            "  +--+\n  |  |\n  O  |\n /|\\ |\n /   |\n     |\n=====" ,
            "  +--+\n  |  |\n  O  |\n /|\\ |\n / \\ |\n     |\n====="
        };
        int idx = Math.min(errors, penjat.length - 1);
        System.out.println(penjat[idx].replace("\\n", "\n"));
    }

    public int mostrarMenuPrincipal () {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nBENVINGUT AL PENJAT!");
        System.out.println("    1. Login");
        System.out.println("    2. Registrar-se");
        System.out.println("Introdueix una opció: ");

        int opcio = sc.nextInt();

        if (opcio != 1 && opcio != 2) {
            System.out.println("Opció incorrecte!");
            return 0;
        } else {
            System.out.println("Carregant...");
            return opcio;
        }
    }

    public void loginCorrecte () {
        System.out.println("Login correcte!");
    }

    public void loginIncorrecte () {
        System.out.println("Login incorrecte!");
    }

    public String[] usuariPromocionar () {
        System.out.println("Introdueix el nom d'usuari a promocionar a admin:");
        String userCanvi = sc.next();
        System.out.println("Introdueix el teu nom d'usuari admin:");
        String userAdmin = sc.next();
        System.out.println("Introdueix la teva contrassenya d'admin:");
        String passAdmin = sc.next();

        return new String[]{userCanvi, userAdmin, passAdmin};
    }

}