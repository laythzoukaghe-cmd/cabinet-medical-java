package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import entity.Utilisateur;
import java.util.ArrayList;
import java.util.List;
import util.SingletonConnection;

public class UtilisateurService {

    private Connection cn;

    public UtilisateurService() {
        cn = SingletonConnection.getConnection();
    }

    // Méthode login
    public Utilisateur login(String login, String password) {
        Utilisateur u = null;

        try {
            String sql = "SELECT * FROM utilisateur WHERE login=? AND password=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, login);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                u = new Utilisateur(
                        rs.getInt("id"),
                        rs.getString("login"),
                        rs.getString("password"),
                        rs.getString("role")   // ⭐ AJOUT DU RÔLE
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return u;
    }

    public List<Utilisateur> getAllMedecins() {
   List<Utilisateur> liste = new ArrayList<>();

    String sql = "SELECT * FROM utilisateur WHERE role = 'medecin'";

    try (PreparedStatement ps = cn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Utilisateur u = new Utilisateur(
                rs.getInt("id"),
                rs.getString("login"),
                rs.getString("password"),
                rs.getString("role")
            );
            liste.add(u);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return liste;}
    
}

