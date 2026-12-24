/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package entity;

public class Consultation {

    private int id;
    private String date;            
    private String description;
    private double prixConsultation;

    private Patient patient;        // Relation
    private Categorie categorie;    // Relation

    // Constructeur vide
    public Consultation() {
        super();
    }

    // Constructeur plein
    public Consultation(int id, String date, String description,
                        double prixConsultation, Patient patient, Categorie categorie) {
        super();
        this.id = id;
        this.date = date;
        this.description = description;
        this.prixConsultation = prixConsultation;
        this.patient = patient;
        this.categorie = categorie;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrixConsultation() {
        return prixConsultation;
    }

    public void setPrixConsultation(double prixConsultation) {
        this.prixConsultation = prixConsultation;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    @Override
    public String toString() {
        return "Consultation [id=" + id + ", patient=" + patient.getNom() + "]";
    }
}
