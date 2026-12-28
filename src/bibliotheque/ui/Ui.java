package bibliotheque.ui;

import bibliotheque.metier.RegleException;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.*;

/** Utilitaires d'interface : formulaires, messages, dates. */
final class Ui {
    static final DateTimeFormatter DATE =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private Ui() { }

    static LocalDate lireDate(String texte) {
        try {
            return LocalDate.parse(texte.trim(), DATE);
        } catch (DateTimeParseException e) {
            throw new RegleException("Date invalide. Format attendu : jj/mm/aaaa.");
        }
    }

    static int lireEntier(String texte, String champ) {
        try {
            return Integer.parseInt(texte.trim());
        } catch (NumberFormatException e) {
            throw new RegleException("« " + champ + " » doit être un nombre entier.");
        }
    }

    static JPanel grille(Object... paires) {
        JPanel p = new JPanel(new GridLayout(0, 2, 8, 8));
        for (int i = 0; i < paires.length; i += 2) {
            p.add(new JLabel((String) paires[i]));
            p.add((Component) paires[i + 1]);
        }
        return p;
    }

    /** Affiche le formulaire jusqu'à validation correcte ou annulation. */
    static boolean formulaire(Component parent, String titre, JPanel champs, Runnable action) {
        while (JOptionPane.showConfirmDialog(parent, champs, titre,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            try {
                action.run();
                return true;
            } catch (RegleException e) {
                erreur(parent, e.getMessage());
            }
        }
        return false;
    }

    static void erreur(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Attention", JOptionPane.WARNING_MESSAGE);
    }

    static void info(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }
}
