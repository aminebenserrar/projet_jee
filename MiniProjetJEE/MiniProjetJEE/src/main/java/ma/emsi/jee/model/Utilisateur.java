package ma.emsi.jee.model;

public class Utilisateur {
    private int id;
    private String login;
    private String password;
    private String role;

    // Constructeur vide (obligatoire en JEE)
    public Utilisateur() {
    }

    // Constructeur avec paramètres
    public Utilisateur(String login, String password) {
        this.login = login;
        this.password = password;
    }

    // Getters et Setters (pour accéder aux données)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }
    public String getRole() { return role; }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public void setRole(String role) { this.role = role; }

}
