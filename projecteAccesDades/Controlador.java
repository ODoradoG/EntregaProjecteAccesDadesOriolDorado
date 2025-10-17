
import java.util.Scanner;

public class Controlador {

    public static void main(String[] args) {
        Model model = new Model();
        Vista vista = new Vista();

        int opcio = vista.mostrarMenuPrincipal();
        boolean logged = false;
        User usuari = null;
        
        if (opcio == 1) {
            String[] loginData = vista.demanaLogin();
            String user = loginData[0];
            String pass = loginData[1];
            int loginResult = model.verficaLogin(user, pass);
            if (loginResult == 2) {
                vista.loginCorrecte();
                logged = true;
                usuari = obtenirUser(user, pass, model);
            } else if (loginResult == 1) {
                vista.mostraMissatge("Contrasenya incorrecta!");
            } else if (loginResult == 0) {
                vista.mostraMissatge("Usuari no existeix. Redirigint a registre...");
                String[] regData = vista.demanaRegister();
                String name = regData[0];
                String userReg = regData[1];
                String passReg = regData[2];
                if (!model.registrarUser(name, userReg, passReg)) {
                    vista.mostraMissatge("Usuari registrat!");
                    logged = true;
                    usuari = obtenirUser(userReg, passReg, model);
                } else {
                    vista.mostraMissatge("No s'ha pogut registrar l'usuari!");
                }
            }
        } else if (opcio == 2) {
            String[] regData = vista.demanaRegister();
            String name = regData[0];
            String user = regData[1];
            String pass = regData[2];
            if (!model.registrarUser(name, user, pass)) {
                vista.mostraMissatge("Usuari registrat!");
                logged = true;
                usuari = obtenirUser(user, pass, model);
            } else {
                vista.mostraMissatge("Ja existeix aquest usuari!");
            }
        }

        while (logged) {
            Scanner sc = new Scanner(System.in);
            int op = vista.mostrarMenuPostLogin();
                if (op == 1) {
                    vista.mostraParaules(model.getParaules());
                    String nova = vista.demanaParaula();
                    model.afegirParaula(nova);
                } else if (op == 2) {
                    jugar(model, vista);
                } else if (op == 3) {
                    String[] dadesPromocio = vista.usuariPromocionar();
                    String userCanvi = dadesPromocio[0];
                    String userAdmin = dadesPromocio[1];
                    String passAdmin = dadesPromocio[2];
                    int resultat = model.afegirAdmin(userCanvi, userAdmin, passAdmin);
                    if (resultat == 0) {
                        vista.mostraMissatge("L'usuari admin no existeix.");
                    } else if (resultat == 1) {
                        vista.mostraMissatge("Contrassenya d'admin incorrecta.");
                    } else if (resultat == 2) {
                        vista.mostraMissatge("L'usuari ha estat promocionat a admin.");
                    } else if (resultat == 3) {
                        vista.mostraMissatge("L'usuari no és admin.");
                    } else if (resultat == 4) {
                        vista.mostraMissatge("L'usuari a promocionar no existeix.");
                    }
                } else if (op == 0) {
                    vista.mostraMissatge("Gràcies per jugar! Fins aviat.");
                    break;
                }
        }
    }

    public static User obtenirUser(String userName, String password, Model model) {
        java.io.File fitxerUsuari = new java.io.File(userName + ".dat");
        if (!fitxerUsuari.exists()) return null;
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(fitxerUsuari))) {
            String linia = br.readLine();
            if (linia != null) {
                String[] dades = linia.split(":");
                if (dades.length == 5 && dades[2].trim().equals(password)) {
                    return new User(dades[0], dades[1], dades[2], "1".equals(dades[3]), Integer.parseInt(dades[4]));
                }
            }
        } catch (Exception e) {}
        return null;
    }

    public static void jugar(Model model, Vista vista) {
        String paraula = model.getParaulaRandom();
        if (paraula == null) {
            vista.mostraMissatge("No hi ha paraules per jugar!");
            return;
        }
        char[] estat = new char[paraula.length()];
        for (int i = 0; i < estat.length; i++) estat[i] = '_';
        int intents = 7;
        int errors = 0;
        java.util.Set<Character> usades = new java.util.HashSet<>();
        while (intents > 0 && new String(estat).contains("_")) {
            vista.mostrarPenjat(errors);
            vista.mostraEstatJoc(estat, intents, usades);
            char lletra = vista.demanaLletra(usades);
            boolean encert = false;
            for (int i = 0; i < paraula.length(); i++) {
                if (Character.toLowerCase(paraula.charAt(i)) == Character.toLowerCase(lletra)) {
                    estat[i] = paraula.charAt(i);
                    encert = true;
                }
            }
            if (!encert) {
                intents--;
                errors++;
            }
        }
        vista.mostrarPenjat(errors);
        if (new String(estat).contains("_")) {
            vista.mostraMissatge("Has perdut! La paraula era: " + paraula);
        } else {
            vista.mostraMissatge("Has guanyat!");
        }
    }

}