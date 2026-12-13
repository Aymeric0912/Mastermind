/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package mastermind.ihm;

/**
 *
 * @author benja
 */
import javax.swing.*;
import java.awt.GridLayout;
import mastermind.modele.*;

public class FenetreJeu extends javax.swing.JFrame {
    private Partie partie;
private final StringBuilder brouillon = new StringBuilder();

private final LigneGraphique[] lignes =
        new LigneGraphique[Partie.MAX_ESSAIS];

private final PionGraphique[] apercu = new PionGraphique[4];

private final JButton[] boutonsCouleur =
        new JButton[Combinaison.COULEURS.length()];

private final boolean demonstration;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FenetreJeu.class.getName());

    /**
     * Creates new form FenetreJeu
     */
    public FenetreJeu() {
        this(false);
    }

    public FenetreJeu(boolean demonstration) {
        this.demonstration = demonstration;

        initComponents();
        construireComposants();
        nouvellePartie();

        pack();
        setLocationRelativeTo(null);}
            private void construireComposants() {

        // Construction du plateau
        zonePlateau.setLayout(
                new GridLayout(lignes.length + 1, 1, 0, 3));

        JPanel entete = new JPanel(
                new GridLayout(1, 7, 4, 0));

        for (String titre : new String[]{
            "Essai", "P1", "P2", "P3", "P4", "BP", "MP"
        }) {
            entete.add(new JLabel(titre, SwingConstants.CENTER));
        }

        zonePlateau.add(entete);

        for (int i = 0; i < lignes.length; i++) {
            lignes[i] = new LigneGraphique(i + 1);
            zonePlateau.add(lignes[i]);
        }

        // Construction du brouillon
        zoneBrouillon.setLayout(
                new GridLayout(1, 4, 3, 0));

        for (int i = 0; i < apercu.length; i++) {
            apercu[i] = new PionGraphique();
            zoneBrouillon.add(apercu[i]);
        }

        // Construction des boutons de couleur
        zoneCouleurs.setLayout(
                new GridLayout(2, 3, 3, 3));

        for (int i = 0; i < boutonsCouleur.length; i++) {

            final String code = String.valueOf(
                    Combinaison.COULEURS.charAt(i));

            JButton bouton = new JButton(code);

            bouton.setBackground(PionGraphique.fond(code));
            bouton.setForeground(PionGraphique.encre(code));
            bouton.setOpaque(true);

            bouton.addActionListener(e -> ajouter(code));

            boutonsCouleur[i] = bouton;
            zoneCouleurs.add(bouton);
        }
    }
    
    
        private void actualiser() {

        int n = partie.getNombreEssais();
        boolean fini = partie.estTerminee();

        // Actualisation du plateau
        for (int i = 0; i < lignes.length; i++) {
            lignes[i].afficher(
                    i < n ? partie.getEssai(i) : null);
        }

        // Actualisation du brouillon
        for (int i = 0; i < apercu.length; i++) {

            String code = i < brouillon.length()
                    ? brouillon.substring(i, i + 1)
                    : "";

            apercu[i].afficher(code);
        }

        // Activation des boutons
        for (JButton bouton : boutonsCouleur) {
            bouton.setEnabled(!fini && brouillon.length() < 4);
        }

        btnRetirer.setEnabled(
                !fini && brouillon.length() > 0);

        btnValider.setEnabled(
                !fini && brouillon.length() == 4);

        btnRejouer.setEnabled(fini);

        // Actualisation des informations
        lblSecret.setText(
                "Secret : " + partie.getSecretRevele());

        if (!fini) {
            lblEtat.setText(
                    "Essai " + (n + 1) + " sur "
                    + Partie.MAX_ESSAIS);
        } else if ("gagnee".equals(partie.getEtat())) {
            lblEtat.setText("Victoire en " + n + " essai(s)");
        } else {
            lblEtat.setText("Perdu en " + n + " essais");
        }
    }

private void ajouter(String code) {
    if (!partie.estTerminee() && brouillon.length() < 4) {
        brouillon.append(code);
        actualiser();
    }
}

private void retirer() {
    if (brouillon.length() > 0) {
        brouillon.deleteCharAt(brouillon.length() - 1);
        actualiser();
    }
}

private void valider() {
    if (brouillon.length() == 4) {
        if (partie.proposer(brouillon.toString())) {
            brouillon.setLength(0);
            actualiser();
        }
    }
}

private void nouvellePartie() {
    Combinaison secret;

    if (demonstration) {
        secret = new Combinaison("RBRV");
    } else {
        secret = Combinaison.tirer(new java.util.Random());
    }

    partie = new Partie(secret);
    brouillon.setLength(0);
    actualiser();
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        zonePlateau = new javax.swing.JPanel();
        zoneCouleurs = new javax.swing.JPanel();
        zoneBrouillon = new javax.swing.JPanel();
        lblEtat = new javax.swing.JLabel();
        lblSecret = new javax.swing.JLabel();
        btnRetirer = new javax.swing.JButton();
        btnValider = new javax.swing.JButton();
        btnRejouer = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Mastermind");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        zonePlateau.setBackground(new java.awt.Color(51, 255, 102));

        javax.swing.GroupLayout zonePlateauLayout = new javax.swing.GroupLayout(zonePlateau);
        zonePlateau.setLayout(zonePlateauLayout);
        zonePlateauLayout.setHorizontalGroup(
            zonePlateauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );
        zonePlateauLayout.setVerticalGroup(
            zonePlateauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );

        getContentPane().add(zonePlateau, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 470, 450));

        zoneCouleurs.setBackground(new java.awt.Color(255, 153, 51));
        zoneCouleurs.setToolTipText("");

        javax.swing.GroupLayout zoneCouleursLayout = new javax.swing.GroupLayout(zoneCouleurs);
        zoneCouleurs.setLayout(zoneCouleursLayout);
        zoneCouleursLayout.setHorizontalGroup(
            zoneCouleursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 280, Short.MAX_VALUE)
        );
        zoneCouleursLayout.setVerticalGroup(
            zoneCouleursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );

        getContentPane().add(zoneCouleurs, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 30, 280, 80));

        zoneBrouillon.setBackground(new java.awt.Color(204, 102, 255));

        javax.swing.GroupLayout zoneBrouillonLayout = new javax.swing.GroupLayout(zoneBrouillon);
        zoneBrouillon.setLayout(zoneBrouillonLayout);
        zoneBrouillonLayout.setHorizontalGroup(
            zoneBrouillonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 280, Short.MAX_VALUE)
        );
        zoneBrouillonLayout.setVerticalGroup(
            zoneBrouillonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        getContentPane().add(zoneBrouillon, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 140, 280, 40));

        lblEtat.setText("Victoire en 10 essais");
        getContentPane().add(lblEtat, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 210, -1, -1));

        lblSecret.setText("Secret : R B R V");
        getContentPane().add(lblSecret, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 230, -1, -1));

        btnRetirer.setText("Retirer le dernier");
        btnRetirer.addActionListener(this::btnRetirerActionPerformed);
        getContentPane().add(btnRetirer, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 240, -1, -1));

        btnValider.setText("Valider");
        btnValider.addActionListener(this::btnValiderActionPerformed);
        getContentPane().add(btnValider, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 280, -1, -1));

        btnRejouer.setText("Rejouer");
        btnRejouer.addActionListener(this::btnRejouerActionPerformed);
        getContentPane().add(btnRejouer, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 320, -1, -1));

        jLabel1.setText("Couleurs");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel2.setText("Proposition en préparation");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRetirerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetirerActionPerformed
       retirer();
    }//GEN-LAST:event_btnRetirerActionPerformed

    private void btnValiderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValiderActionPerformed
        valider();
    }//GEN-LAST:event_btnValiderActionPerformed

    private void btnRejouerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRejouerActionPerformed
 
    nouvellePartie();
    }//GEN-LAST:event_btnRejouerActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FenetreJeu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRejouer;
    private javax.swing.JButton btnRetirer;
    private javax.swing.JButton btnValider;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lblEtat;
    private javax.swing.JLabel lblSecret;
    private javax.swing.JPanel zoneBrouillon;
    private javax.swing.JPanel zoneCouleurs;
    private javax.swing.JPanel zonePlateau;
    // End of variables declaration//GEN-END:variables
}
