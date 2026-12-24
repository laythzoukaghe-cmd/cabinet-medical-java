package entity;

public class Medecin extends Utilisateur {

    // Constructeur vide
    public Medecin() {
        super();
        this.setRole("medecin");   // ⭐ Le rôle est défini automatiquement
    }

    // Constructeur plein
    public Medecin(int id, String login, String password) {
        super(id, login, password, "medecin");  // ⭐ Appel du constructeur parent AVEC rôle
    }

    @Override
    public String toString() {
        return "Medecin : " + super.toString();
    }
}
