
public class User {
    private String name; 
    private String user; 
    private String password;
    private boolean admin;
    private int punts;

    public User() {
        this.name = "";
        this.user = "";
        this.password = "";
        this.admin = false;
        this.punts = 0;
    }

    public User(String name, String user, String password, boolean admin, int punts) {
        this.name = name;
        this.user = user;
        this.password = password;
        this.admin = admin;
        this.punts = punts;
    }

    public User(User obj) {
        this.name = obj.name;
        this.user = obj.user;
        this.password = obj.password;
        this.admin = obj.admin;
        this.punts = obj.punts;
    }

    public String getName() {
        return name;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }

    public boolean isAdmin() {
        return admin;
    }

    public int getPunts() {
        return punts;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public void setPunts(int punts) {
        this.punts = punts;
    }

    @Override
    public String toString() {
        return "Usuari{" +
               "Nom='" + name + '\'' +
               ", Usuari='" + user + '\'' +
               ", Admin=" + admin +
               ", Punts=" + punts +
               '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User other = (User) o;
        return this.user.equals(other.user);
    }

    @Override
    public int hashCode() {
        return user.hashCode();
    }
}

