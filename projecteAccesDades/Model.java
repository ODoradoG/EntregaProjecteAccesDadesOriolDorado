
import java.io.IOException;

public class Model {
    public java.util.List<String> getParaules() {
        java.util.List<String> paraules = new java.util.ArrayList<>();
        java.io.File fitxer = new java.io.File("paraules.txt");
        if (!fitxer.exists()) {
            System.err.println("No es troba el fitxer paraules.txt");
        } else {
            try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(fitxer))) {
                String linia;
                while ((linia = br.readLine()) != null) {
                    if (!linia.trim().isEmpty()) paraules.add(linia.trim());
                }
            } catch (IOException e) {
                System.err.println("Error llegint paraules.txt: " + e.getMessage());
            }
        }
        return paraules;
    }

    public void afegirParaula(String paraula) {
        try (java.io.BufferedWriter bw = new java.io.BufferedWriter(new java.io.FileWriter("paraules.txt", true))) {
            bw.write(paraula.trim());
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Error escrivint paraula: " + e.getMessage());
        }
    }

    public String getParaulaRandom() {
        java.util.List<String> paraules = getParaules();
        if (paraules.isEmpty()) return null;
        int idx = new java.util.Random().nextInt(paraules.size());
        return paraules.get(idx);
    }

    public int verficaLogin(String userName, String password) {
        java.io.File fitxerUsuari = new java.io.File(userName + ".dat");
        if (!fitxerUsuari.exists()) {
            return 0;
        }
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(fitxerUsuari))) {
            String linia = br.readLine();
            if (linia != null) {
                String[] dades = linia.split(":");
                if (dades.length == 5) {
                    String pass = dades[2].trim();
                    if (pass.equals(password)) {
                        return 2;
                    } else {
                        return 1;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error llegint fitxer d'usuari: " + e.getMessage());
        }
        return 0;
    }

    public boolean registrarUser(String name, String userName, String pass) {
        java.io.File fitxerUsuari = new java.io.File(userName + ".dat");
        if (fitxerUsuari.exists()) {
            return true;
        }
        User user = new User(name, userName, pass, false, 0);
        try (java.io.BufferedWriter bw = new java.io.BufferedWriter(new java.io.FileWriter(fitxerUsuari))) {
            String liniaNou = user.getName() + ":" + user.getUser() + ":" + user.getPassword() + ":" + (user.isAdmin() ? "1" : "0") + ":" + user.getPunts();
            bw.write(liniaNou);
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Error escrivint fitxer d'usuari: " + e.getMessage());
            return false;
        }
        return false;
    }

    public int afegirAdmin (String nomUsuariAfegir, String nomUsuariAdmin, String passwordAdmin) {
        java.io.File fitxerUsuari = new java.io.File(nomUsuariAdmin + ".dat");
        if (!fitxerUsuari.exists()) {
            return 0;
        }
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(fitxerUsuari))) {
            String linia = br.readLine();
            if (linia != null) {
                String[] dades = linia.split(":");
                if (dades.length == 5) {
                    String pass = dades[2].trim();
                    String esAdmin = dades[3].trim();
                    if (!esAdmin.equals("1")) {
                        return 3;
                    }
                    if (pass.equals(passwordAdmin)) {
                        java.io.File fitxerUsuariCanvi = new java.io.File(nomUsuariAfegir + ".dat");
                        if (!fitxerUsuariCanvi.exists()) {
                            return 4;
                        }
                        try (java.io.BufferedReader brCanvi = new java.io.BufferedReader(new java.io.FileReader(fitxerUsuariCanvi))) {
                            String dadesUser = brCanvi.readLine();
                            if (dadesUser != null) {
                                String[] dadesCanvi = dadesUser.split(":");
                                if (dadesCanvi.length == 5) {
                                    dadesCanvi[3] = "1"; 
                                    try (java.io.BufferedWriter bwCanvi = new java.io.BufferedWriter(new java.io.FileWriter(fitxerUsuariCanvi))) {
                                        String dadesActualitzades = String.join(":", dadesCanvi);
                                        bwCanvi.write(dadesActualitzades);
                                        bwCanvi.newLine();
                                    } catch (IOException e) {
                                        System.err.println("Error escrivint fitxer d'usuari a canviar: " + e.getMessage());
                                        return 0;
                                    }
                                }
                            }

                        } catch (IOException e) {
                            System.err.println("Error llegint fitxer d'usuari a canviar: " + e.getMessage());
                            return 0;
                        }
                        return 2;
                    } else {
                        return 1;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error llegint fitxer d'usuari: " + e.getMessage());
        }
        return 0;
    }

}
