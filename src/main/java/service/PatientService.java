/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;



import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import entity.Patient;
import util.SingletonConnection;

public class PatientService {

    private Connection cn;

    public PatientService() {
        cn = SingletonConnection.getConnection();
    }

    // Ajouter un patient
    public boolean addPatient(Patient p) {
        try {
            String sql = "INSERT INTO patient(nom, telephone, email) VALUES(?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, p.getNom());
            ps.setString(2, p.getTelephone());
            ps.setString(3, p.getEmail());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Modifier patient
    public boolean updatePatient(Patient p) {
        try {
            String sql = "UPDATE patient SET nom=?, telephone=?, email=? WHERE id=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, p.getNom());
            ps.setString(2, p.getTelephone());
            ps.setString(3, p.getEmail());
            ps.setInt(4, p.getId());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer patient
    public boolean deletePatient(int id) {
        try {
            String sql = "DELETE FROM patient WHERE id=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Lister tous les patients
    public List<Patient> getAllPatients() {
        List<Patient> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM patient";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Patient p = new Patient(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("telephone"),
                    rs.getString("email")
                );

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}

