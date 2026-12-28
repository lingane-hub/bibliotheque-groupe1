package bibliotheque.ui;

import bibliotheque.metier.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import javax.swing.*;

class PanneauStatistiques extends JPanel {
    private final FenetrePrincipale fenetre;

    PanneauStatistiques(FenetrePrincipale fenetre) {
        super(new BorderLayout(12, 12));
        this.fenetre = fenetre;
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
    }

    void rafraichir() {
        removeAll();
        Bibliotheque b = fenetre.bib;
        JPanel cartes = new JPanel(new GridLayout(1, 4, 12, 0));
        cartes.add(carte("Ouvrages", b.getOuvrages().size()));
        cartes.add(carte("Adhérents", b.getAdherents().size()));
        cartes.add(carte("Emprunts en cours", b.empruntsEnCours().size()));
        cartes.add(carte("Emprunts en retard", b.empruntsEnRetard().size()));
        add(cartes, BorderLayout.NORTH);

        List<Map.Entry<Ouvrage, Long>> top = b.ouvragesLesPlusEmpruntes(5);
        long max = top.isEmpty() ? 1 : top.get(0).getValue();
        JPanel classement = new JPanel(new GridLayout(5, 1, 0, 8));
        classement.setBorder(BorderFactory.createTitledBorder("Ouvrages les plus empruntés"));
        for (Map.Entry<Ouvrage, Long> e : top) {
            JProgressBar barre = new JProgressBar(0, (int) max);
            barre.setValue(e.getValue().intValue());
            barre.setStringPainted(true);
            barre.setString(e.getKey().getTitre() + " : " + e.getValue() + " emprunt(s)");
            classement.add(barre);
        }
        add(classement, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    private JComponent carte(String titre, int valeur) {
        JLabel l = new JLabel("<html><center><font size=7>" + valeur + "</font><br>" + titre + "</center></html>",
                SwingConstants.CENTER);
        l.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEtchedBorder(),
                BorderFactory.createEmptyBorder(14, 8, 14, 8)));
        return l;
    }
}
