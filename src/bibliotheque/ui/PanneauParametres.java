package bibliotheque.ui;

import bibliotheque.metier.Parametres;
import java.awt.*;
import javax.swing.*;

class PanneauParametres extends JPanel {
    private final FenetrePrincipale fenetre;
    private final JTextField etudiant = new JTextField(8);
    private final JTextField enseignant = new JTextField(8);
    private final JTextField penalite = new JTextField(8);

    PanneauParametres(FenetrePrincipale fenetre) {
        super(new FlowLayout(FlowLayout.LEFT, 16, 16));
        this.fenetre = fenetre;
        JButton valider = new JButton("Enregistrer");
        valider.addActionListener(e -> fenetre.executer(() -> {
            fenetre.bib.getParametres().modifier(
                    Ui.lireEntier(etudiant.getText(), "Durée étudiant"),
                    Ui.lireEntier(enseignant.getText(), "Durée enseignant"),
                    Ui.lireEntier(penalite.getText(), "Pénalité"));
            Ui.info(this, "Paramètres enregistrés.");
        }));
        add(Ui.grille("Durée de prêt étudiant (jours)", etudiant,
                "Durée de prêt enseignant (jours)", enseignant,
                "Pénalité par jour et par ouvrage (FCFA)", penalite,
                "", valider));
    }

    void rafraichir() {
        Parametres p = fenetre.bib.getParametres();
        etudiant.setText(String.valueOf(p.getDureeEtudiant()));
        enseignant.setText(String.valueOf(p.getDureeEnseignant()));
        penalite.setText(String.valueOf(p.getPenaliteParJour()));
    }
}
