/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;



import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import entity.Categorie;
import util.SingletonConnection;

public class CategorieService {

    private Connection cn;

    public CategorieService() {
        cn = SingletonConnection.getConnection();
    }

    public List<Categorie> getAllCategories() {
        List<Categorie> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM categorie";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Categorie c = new Categorie(
                    rs.getInt("id"),
                    rs.getString("designation"),
                    rs.getString("description")
                );
                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
