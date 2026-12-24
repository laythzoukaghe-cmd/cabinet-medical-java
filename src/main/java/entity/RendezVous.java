package entity;

public class RendezVous {

    private int id;
    private String dateRdv;
    private String heureRdv;
    private String statut;

    private String motif;        // 🔥 Nouveau
    private Patient patient;     // OK
    private Utilisateur medecin; // 🔥 Nouveau

    // ============================
    //   CONSTRUCTEURS
    // ============================

    public RendezVous() {}

    public RendezVous(int id, String dateRdv, String heureRdv,
                      String statut, String motif,
                      Patient patient, Utilisateur medecin) {
        this.id = id;
        this.dateRdv = dateRdv;
        this.heureRdv = heureRdv;
        this.statut = statut;
        this.motif = motif;
        this.patient = patient;
        this.medecin = medecin;
    }

    public RendezVous(String dateRdv, String heureRdv,
                      String statut, String motif,
                      Patient patient, Utilisateur medecin) {
        this.dateRdv = dateRdv;
        this.heureRdv = heureRdv;
        this.statut = statut;
        this.motif = motif;
        this.patient = patient;
        this.medecin = medecin;
    }

    // Ancien constructeur (si besoin)
    public RendezVous(int id, String dateRdv, String heureRdv,
                      String statut, Patient patient) {
        this.id = id;
        this.dateRdv = dateRdv;
        this.heureRdv = heureRdv;
        this.statut = statut;
        this.patient = patient;
    }

    // ============================
    //     GETTERS / SETTERS
    // ============================

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getDateRdv() { return dateRdv; }

    public void setDateRdv(String dateRdv) { this.dateRdv = dateRdv; }

    public String getHeureRdv() { return heureRdv; }

    public void setHeureRdv(String heureRdv) { this.heureRdv = heureRdv; }

    public String getStatut() { return statut; }

    public void setStatut(String statut) { this.statut = statut; }

    public Patient getPatient() { return patient; }

    public void setPatient(Patient patient) { this.patient = patient; }

    public String getMotif() { return motif; }

    public void setMotif(String motif) { this.motif = motif; }

    public Utilisateur getMedecin() { return medecin; }

    public void setMedecin(Utilisateur medecin) { this.medecin = medecin; }

    // ============================
    //     TO STRING
    // ============================

    @Override
    public String toString() {
        String nomPatient = (patient != null) ? patient.getNom() : "";
        String nomMedecin = (medecin != null) ? medecin.getLogin() : "";
        return dateRdv + " " + heureRdv + " - " + nomPatient +
                " avec " + nomMedecin + " (" + statut + ")";
    }
}
