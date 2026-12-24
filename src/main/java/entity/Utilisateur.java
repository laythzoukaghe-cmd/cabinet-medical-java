package entity;

public class Utilisateur {

    private int id;
    private String login;
    private String password;
    private String role; // ⭐ AJOUT DU RÔLE

    // Constructeur vide
    public Utilisateur() {
        super();
    }

    // Constructeur plein
    public Utilisateur(int id, String login, String password, String role) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.role = role;
    }

    public Utilisateur(int aInt, String string, Object object) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {          // ⭐ GET ROLE
        return role;
    }

    public void setRole(String role) { // ⭐ SET ROLE
        this.role = role;
    }

    @Override
    public String toString() {
        return "Utilisateur [id=" + id + ", login=" + login + ", role=" + role + "]";
    }
}
