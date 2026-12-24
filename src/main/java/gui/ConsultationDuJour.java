package gui;

import service.ConsultationService;
import entity.Consultation;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class ConsultationDuJour extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(ConsultationDuJour.class.getName());

    private ConsultationService service = new ConsultationService();
    private DefaultTableModel model;

    public ConsultationDuJour() {
        initComponents();
        setLocationRelativeTo(null);
        initTable();
        chargerConsultationsDuJour();
    }

    private void initTable() {
        model = (DefaultTableModel) tblConsultations.getModel();
        model.setColumnIdentifiers(new Object[]{
            "ID", "Patient", "Catégorie", "Description", "Prix"
        });
        model.setRowCount(0);
    }

    private void chargerConsultationsDuJour() {
        model.setRowCount(0);

    // normaliser aussi la date du jour !
    String today = LocalDate.now().toString().trim();
    String todayNorm = normaliserDate(today);

    List<Consultation> liste = service.getAllConsultations();

    for (Consultation c : liste) {

        if (c.getDate() == null) continue;

        String d = c.getDate().trim();
        String dateNorm = normaliserDate(d);

        if (dateNorm.equals(todayNorm)) {
            model.addRow(new Object[]{
                c.getId(),
                c.getPatient().getNom(),
                c.getCategorie().getDesignation(),
                c.getDescription(),
                c.getPrixConsultation()
            });
            }
        } 
    }
    private String normaliserDate(String d) {

    // si déjà au format YYYY-MM-DD
    if (d.matches("\\d{4}-\\d{2}-\\d{2}")) {
        return d;
    }

    // format du type YYYY-MM-D  (comme 2025-12-6)
    if (d.matches("\\d{4}-\\d{2}-\\d{1}")) {
        return d.substring(0, 8) + "0" + d.substring(8);
    }

    // format du type YYYY-M-DD  (rare mais on gère)
    if (d.matches("\\d{4}-\\d{1}-\\d{2}")) {
        return d.substring(0, 5) + "0" + d.substring(5);
    }

    // format du type YYYY-M-D  (comme 2025-7-3)
    if (d.matches("\\d{4}-\\d{1}-\\d{1}")) {
        String[] t = d.split("-");
        String month = t[1].length()==1 ? "0"+t[1] : t[1];
        String day = t[2].length()==1 ? "0"+t[2] : t[2];
        return t[0] + "-" + month + "-" + day;
    }

    // Si rien ne correspond
    return d;
}



    // --------------------------------------------------------------------
    // ------------------------- DESIGN NETBEANS --------------------------
    // ----------------------- NE PAS MODIFIER ----------------------------
    // -------------------
     @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitre = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblConsultations = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitre.setText("CONSULTATION DU JOUR");

        tblConsultations.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblConsultations);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(137, 137, 137)
                .addComponent(lblTitre, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(53, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(lblTitre)
                .addGap(49, 49, 49)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(54, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info :
                    javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                }
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new ConsultationDuJour().setVisible(true));
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitre;
    private javax.swing.JTable tblConsultations;
    // End of variables declaration//GEN-END:variables
}
    

   
