/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;



import java.sql.Connection;
import util.SingletonConnection;

public class testConnexion {

    public static void main(String[] args) {
        Connection cn = SingletonConnection.getConnection();

        if (cn != null) {
            System.out.println("✅ Connexion OK !");
        } else {
            System.out.println("❌ Connexion échouée !");
        }
    }
}

