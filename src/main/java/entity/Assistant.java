package entity;

public class Assistant extends Utilisateur {

    // Constructeur vide
    public Assistant() {
        super();
        this.setRole("assistant");  // ⭐ rôle défini automatiquement
    }

    // Constructeur plein
    public Assistant(int id, String login, String password) {
        super(id, login, password, "assistant");  // ⭐ rôle envoyé au parent
    }

    @Override
    public String toString() {
        return "Assistant : " + super.toString();
    }
}
