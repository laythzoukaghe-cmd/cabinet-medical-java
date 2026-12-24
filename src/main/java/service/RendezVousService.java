package service;

import entity.Patient;
import entity.RendezVous;
import entity.Utilisateur;
import util.SingletonConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RendezVousService {

    private Connection cnx;

    public RendezVousService() {
        cnx = SingletonConnection.getConnection();
    }

    // ===============================
    //   AJOUTER UN RENDEZ-VOUS
    // ===============================
    public boolean addRendezVous(RendezVous rdv) {
        String sql = "INSERT INTO rendezvous(date_rdv, heure_rdv, statut, motif, patient_id, medecin_id) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setString(1, rdv.getDateRdv());
            ps.setString(2, rdv.getHeureRdv());
            ps.setString(3, rdv.getStatut());
            ps.setString(4, rdv.getMotif());
            ps.setInt(5, rdv.getPatient().getId());
            ps.setInt(6, rdv.getMedecin().getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ===============================
    //   MODIFIER UN RENDEZ-VOUS
    // ===============================
    public boolean updateRendezVous(RendezVous rdv) {
        String sql = "UPDATE rendezvous SET "
                   + "date_rdv = ?, heure_rdv = ?, statut = ?, motif = ?, "
                   + "patient_id = ?, medecin_id = ? "
                   + "WHERE id = ?";

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setString(1, rdv.getDateRdv());
            ps.setString(2, rdv.getHeureRdv());
            ps.setString(3, rdv.getStatut());
            ps.setString(4, rdv.getMotif());
            ps.setInt(5, rdv.getPatient().getId());
            ps.setInt(6, rdv.getMedecin().getId());
            ps.setInt(7, rdv.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ===============================
    //   SUPPRIMER UN RENDEZ-VOUS
    // ===============================
    public boolean deleteRendezVous(int id) {
        String sql = "DELETE FROM rendezvous WHERE id = ?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ===============================
    //   RÉCUPÉRER TOUS LES RENDEZ-VOUS
    // ===============================
    public List<RendezVous> getAllRendezVous() {
        List<RendezVous> liste = new ArrayList<>();

        String sql = """
                SELECT 
                    r.id, r.date_rdv, r.heure_rdv, r.statut, r.motif,
                    p.id AS pid, p.nom AS pnom, p.telephone AS ptel, p.email AS pmail,
                    u.id AS mid, u.login AS mlogin
                FROM rendezvous r
                JOIN patient p ON r.patient_id = p.id
                JOIN utilisateur u ON r.medecin_id = u.id
                """;

        try (Statement st = cnx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Patient p = new Patient(
                        rs.getInt("pid"),
                        rs.getString("pnom"),
                        rs.getString("ptel"),
                        rs.getString("pmail")
                );

                Utilisateur m = new Utilisateur(
                        rs.getInt("mid"),
                        rs.getString("mlogin"),
                        null,
                        "medecin"
                );

                RendezVous rdv = new RendezVous(
                        rs.getInt("id"),
                        rs.getString("date_rdv"),
                        rs.getString("heure_rdv"),
                        rs.getString("statut"),
                        rs.getString("motif"),
                        p,
                        m
                );

                liste.add(rdv);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }
}
