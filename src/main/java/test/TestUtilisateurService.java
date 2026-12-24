/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;


import entity.Utilisateur;
import service.UtilisateurService;

public class TestUtilisateurService {

    public static void main(String[] args) {

        UtilisateurService us = new UtilisateurService();

        // Test 1 : bon login / bon password
        Utilisateur u1 = us.login("assistant1", "1234");

        if (u1 != null) {
            System.out.println("✅ Connexion réussie pour : " + u1.getLogin());
        } else {
            System.out.println("❌ Échec de connexion (assistant1 / 1234)");
        }

        // Test 2 : mauvais mot de passe
        Utilisateur u2 = us.login("assistant1", "wrong");

        if (u2 != null) {
            System.out.println("⚠ Problème : connexion acceptée avec mauvais mot de passe !");
        } else {
            System.out.println("✅ Mauvais mot de passe bien refusé.");
        }
    }
}


