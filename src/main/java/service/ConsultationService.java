package service;

import entity.Categorie;
import entity.Consultation;
import entity.Patient;
import util.SingletonConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultationService {

    private Connection cn;

    // 🔹 Constructeur : on récupère la connexion UNE SEULE FOIS
    public ConsultationService() {
        cn = SingletonConnection.getConnection();
        if (cn == null) {
            System.out.println("ATTENTION : connexion BD nulle dans ConsultationService !");
        }
    }

    // ================== 1) STATS MENSUELLES ==================

    // [0] = nb consultations, [1] = CA total
    public double[] getStatsMensuelles(String anneeMois) {
        double[] stats = new double[2];

        String sql = "SELECT COUNT(*) AS nb, COALESCE(SUM(prixConsultation), 0) AS ca "
                   + "FROM consultation "
                   + "WHERE `date` LIKE ?";

        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, anneeMois + "%");  // ex : "2025-12%"
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    stats[0] = rs.getInt("nb");
                    stats[1] = rs.getDouble("ca");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return stats;
    }

    // liste de [date, nbConsult, CA] pour la JTable du bilan
    public List<Object[]> getStatsParJour(String anneeMois) {
        List<Object[]> liste = new ArrayList<>();

    if (cn == null) {
        cn = SingletonConnection.getConnection();
    }

    String sql = "SELECT `date` AS jour, "
               + "COUNT(*) AS nb, "
               + "COALESCE(SUM(prixConsultation), 0) AS ca "
               + "FROM consultation "
               + "WHERE `date` LIKE ? "
               + "GROUP BY `date` "
               + "ORDER BY `date`";

        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, anneeMois + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String jour = rs.getString("jour");
                    int nb = rs.getInt("nb");
                    double ca = rs.getDouble("ca");

                    liste.add(new Object[]{ jour, nb, ca });
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    // ================== 2) CRUD CONSULTATIONS ==================
     public List<Consultation> getAllConsultations() {
    List<Consultation> liste = new ArrayList<>();

    String sql =
        "SELECT c.id AS cid, c.date AS cdate, c.description AS cdesc, c.prixConsultation AS cprix, " +
        "       p.id AS pid, p.nom AS pnom, p.telephone AS ptel, p.email AS pmail, " +
        "       cat.id AS catid, cat.designation AS catdes, cat.description AS catdesc " +
        "FROM consultation c " +
        "JOIN patient p ON c.patient_id = p.id " +
        "JOIN categorie cat ON c.categorie_id = cat.id";

    try (PreparedStatement ps = cn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Patient p = new Patient(
                rs.getInt("pid"),
                rs.getString("pnom"),
                rs.getString("ptel"),
                rs.getString("pmail")
            );

            Categorie cat = new Categorie(
                rs.getInt("catid"),
                rs.getString("catdes"),
                rs.getString("catdesc")
            );

            Consultation c = new Consultation(
                rs.getInt("cid"),
                rs.getString("cdate"),
                rs.getString("cdesc"),
                rs.getDouble("cprix"),
                p,
                cat
            );

            liste.add(c);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return liste;
}


    public boolean addConsultation(Consultation c) {
        String sql =
            "INSERT INTO consultation(`date`, description, prixConsultation, patient_id, categorie_id) "
          + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getDate());
            ps.setString(2, c.getDescription());
            ps.setDouble(3, c.getPrixConsultation());
            ps.setInt(4, c.getPatient().getId());
            ps.setInt(5, c.getCategorie().getId());

            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteConsultation(Integer id) {
        String sql = "DELETE FROM consultation WHERE id = ?";

        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
