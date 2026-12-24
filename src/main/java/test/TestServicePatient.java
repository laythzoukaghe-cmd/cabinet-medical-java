/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;



import entity.Patient;
import service.PatientService;
import java.util.List;

public class TestServicePatient {

    public static void main(String[] args) {

        PatientService ps = new PatientService();

        // 1) Tester l'ajout d'un patient
        Patient p1 = new Patient(0, "Patient Test", "0600000000", "test@exemple.com");

        boolean ok = ps.addPatient(p1);

        if (ok) {
            System.out.println("✅ Patient ajouté avec succès !");
        } else {
            System.out.println("❌ Erreur lors de l'ajout du patient !");
        }

        // 2) Tester la récupération de tous les patients
        List<Patient> patients = ps.getAllPatients();

        System.out.println("📋 Liste des patients :");
        for (Patient p : patients) {
            System.out.println(" - " + p.getId() + " | " + p.getNom() + " | " + p.getTelephone());
        }
    }
}

