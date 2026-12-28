package bibliotheque.ui;

import bibliotheque.metier.*;
import javax.swing.*;

class PanneauOuvrages extends PanneauListe<Ouvrage> {
    PanneauOuvrages(FenetrePrincipale f) {
        super(f, "Code", "Titre", "Auteur", "Catégorie", "État");
        bouton("Ajouter", () -> saisir(null));
        bouton("Modifier", () -> saisir(selection()));
        bouton("Supprimer", () -> {
            Ouvrage o = selection();
            if (JOptionPane.showConfirmDialog(this, "Supprimer « " + o.getTitre() + " » ?",
                    "Confirmation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                fenetre.bib.supprimerOuvrage(o);
            }
        });
    }

    private void saisir(Ouvrage o) {
        JTextField code = new JTextField(o == null ? "" : o.getCode(), 20);
        code.setEditable(o == null);
        JTextField titre = new JTextField(o == null ? "" : o.getTitre());
        JTextField auteur = new JTextField(o == null ? "" : o.getAuteur());
        JComboBox<String> categorie = new JComboBox<>(
                fenetre.bib.getCategories().stream().map(Categorie::getNom).toArray(String[]::new));
        categorie.setEditable(true);
        if (o != null) categorie.setSelectedItem(o.getCategorie().getNom());
        Ui.formulaire(this, o == null ? "Nouvel ouvrage" : "Modifier l'ouvrage",
                Ui.grille("Code *", code, "Titre *", titre, "Auteur *", auteur, "Catégorie *", categorie),
                () -> {
                    String cat = String.valueOf(categorie.getEditor().getItem());
                    if (o == null) fenetre.bib.ajouterOuvrage(code.getText(), titre.getText(), auteur.getText(), cat);
                    else fenetre.bib.modifierOuvrage(o, titre.getText(), auteur.getText(), cat);
                });
    }

    @Override protected Iterable<Ouvrage> source() { return fenetre.bib.getOuvrages(); }

    @Override protected Object[] ligne(Ouvrage o) {
        return new Object[]{o.getCode(), o.getTitre(), o.getAuteur(), o.getCategorie(),
                o.isDisponible() ? "Disponible" : "Emprunté"};
    }
}
