/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SingletonConnection {

    private static Connection connection;

    // Bloc statique exécuté une seule fois
    static {
        try {
            // Charger le driver MySQL (assure-toi que le connector est dans les Libraries)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // URL de la base de données
            String url = "jdbc:mysql://localhost:3306/cabinet_medical";
            String user = "root";      // à adapter
            String password = "";      // à adapter

            connection = DriverManager.getConnection(url, user, password);

            System.out.println("Connexion établie avec succès !");

        } catch (ClassNotFoundException e) {
            System.out.println("Driver MySQL introuvable !");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Erreur de connexion à la base !");
            e.printStackTrace();
        }
    }

    public static PreparedStatement prepareStatement(String sql) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // Constructeur privé pour empêcher new SingletonConnection()
    private SingletonConnection() {
    }

    // Méthode statique pour récupérer la connexion
    public static Connection getConnection() {
        return connection;
    }
}
