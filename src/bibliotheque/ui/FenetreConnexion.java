package bibliotheque.ui;

import bibliotheque.dao.DepotDonnees;
import bibliotheque.metier.*;
import javax.swing.*;

public class FenetreConnexion extends JFrame {
    public FenetreConnexion(Bibliotheque bib, DepotDonnees depot) {
        super("Connexion - Bibliothèque universitaire");
        JTextField login = new JTextField(18);
        JPasswordField motDePasse = new JPasswordField(18);
        JButton valider = new JButton("Se connecter");
        valider.addActionListener(e -> {
            try {
                Utilisateur u = bib.authentifier(login.getText().trim(), new String(motDePasse.getPassword()));
                dispose();
                new FenetrePrincipale(bib, depot, u).setVisible(true);
            } catch (RegleException ex) {
                Ui.erreur(this, ex.getMessage());
                motDePasse.setText("");
            }
        });
        JPanel p = Ui.grille("Identifiant", login, "Mot de passe", motDePasse, "", valider);
        p.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        add(p);
        getRootPane().setDefaultButton(valider);
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
}
