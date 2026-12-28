package bibliotheque.ui;

import bibliotheque.dao.DepotDonnees;
import bibliotheque.metier.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/** Fenêtre principale : menu et onglets selon le rôle connecté. */
class FenetrePrincipale extends JFrame {
    final Bibliotheque bib;
    private final DepotDonnees depot;
    private final JTabbedPane onglets = new JTabbedPane();
    private final List<Runnable> rafraichissements = new ArrayList<>();

    FenetrePrincipale(Bibliotheque bib, DepotDonnees depot, Utilisateur u) {
        super("Bibliothèque universitaire - " + u.getRole());
        this.bib = bib;
        this.depot = depot;
        if (u instanceof Bibliothecaire) {
            PanneauOuvrages o = new PanneauOuvrages(this);
            PanneauAdherents a = new PanneauAdherents(this);
            PanneauEmprunts e = new PanneauEmprunts(this);
            ajouter("Ouvrages", o, o::rafraichir);
            ajouter("Adhérents", a, a::rafraichir);
            ajouter("Emprunts et retours", e, e::rafraichir);
        } else {
            PanneauStatistiques s = new PanneauStatistiques(this);
            PanneauParametres p = new PanneauParametres(this);
            ajouter("Statistiques", s, s::rafraichir);
            ajouter("Paramètres", p, p::rafraichir);
        }

        JMenu fichier = new JMenu("Fichier");
        JMenuItem deconnexion = new JMenuItem("Se déconnecter");
        deconnexion.addActionListener(e -> {
            dispose();
            new FenetreConnexion(bib, depot).setVisible(true);
        });
        JMenuItem quitter = new JMenuItem("Quitter");
        quitter.addActionListener(e -> dispose());
        fichier.add(deconnexion);
        fichier.add(quitter);
        JMenu aller = new JMenu("Navigation");
        for (int i = 0; i < onglets.getTabCount(); i++) {
            int index = i;
            JMenuItem item = new JMenuItem(onglets.getTitleAt(i));
            item.addActionListener(e -> onglets.setSelectedIndex(index));
            aller.add(item);
        }
        JMenuBar barre = new JMenuBar();
        barre.add(fichier);
        barre.add(aller);
        setJMenuBar(barre);

        add(onglets);
        rafraichirTout();
        setSize(1100, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void ajouter(String titre, JComponent panneau, Runnable rafraichir) {
        onglets.addTab(titre, panneau);
        rafraichissements.add(rafraichir);
    }

    private void rafraichirTout() { rafraichissements.forEach(Runnable::run); }

    /** Exécute une action métier, sauvegarde puis actualise l'affichage. */
    void executer(Runnable action) {
        try {
            action.run();
            depot.sauvegarder(bib);
        } catch (RegleException e) {
            Ui.erreur(this, e.getMessage());
        } catch (IOException e) {
            Ui.erreur(this, "Impossible d'enregistrer les données : " + e.getMessage());
        }
        rafraichirTout();
    }
}
