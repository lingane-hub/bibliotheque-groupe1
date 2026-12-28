package bibliotheque;

import bibliotheque.dao.DepotDonnees;
import bibliotheque.dao.DepotFichier;
import bibliotheque.metier.Bibliotheque;
import bibliotheque.ui.FenetreConnexion;
import java.io.IOException;
import java.nio.file.Paths;
import javax.swing.*;

public final class Main {
    private Main() { }

    public static void main(String[] args) {
        java.util.Locale.setDefault(java.util.Locale.FRANCE);
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            } catch (ReflectiveOperationException | UnsupportedLookAndFeelException e) {
                System.err.println("Thème Nimbus indisponible : " + e.getMessage());
            }
            DepotDonnees depot = new DepotFichier(Paths.get("donnees", "bibliotheque.dat"));
            try {
                Bibliotheque bib = depot.charger();
                new FenetreConnexion(bib, depot).setVisible(true);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Chargement impossible : " + e.getMessage(),
                        "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
