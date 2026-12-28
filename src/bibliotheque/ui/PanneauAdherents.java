package bibliotheque.ui;

import bibliotheque.metier.*;
import javax.swing.*;

class PanneauAdherents extends PanneauListe<Adherent> {
    PanneauAdherents(FenetrePrincipale f) {
        super(f, "Matricule", "Nom", "Prénom", "Téléphone", "Type", "Filière / Dépt", "En cours", "Dû (FCFA)", "Statut");
        bouton("Inscrire", () -> saisir(null));
        bouton("Modifier", () -> saisir(selection()));
        bouton("Suspendre / Réactiver", () -> {
            Adherent a = selection();
            a.setSuspendu(!a.isSuspendu());
        });
        bouton("Encaisser les pénalités", () -> {
            Adherent a = selection();
            long du = fenetre.bib.penalitesImpayees(a);
            fenetre.bib.payerPenalites(a);
            Ui.info(this, "Paiement de " + du + " FCFA enregistré.");
        });
    }

    private void saisir(Adherent a) {
        JComboBox<String> type = new JComboBox<>(new String[]{"Étudiant", "Enseignant"});
        if (a != null) type.setSelectedItem(a.getType());
        type.setEnabled(a == null);
        JTextField matricule = new JTextField(a == null ? "" : a.getMatricule(), 20);
        matricule.setEditable(a == null);
        JTextField nom = new JTextField(a == null ? "" : a.getNom());
        JTextField prenom = new JTextField(a == null ? "" : a.getPrenom());
        JTextField tel = new JTextField(a == null ? "" : a.getTelephone());
        JTextField ratt = new JTextField(a == null ? "" : a.getRattachement());
        Ui.formulaire(this, a == null ? "Inscription" : "Mise à jour",
                Ui.grille("Type", type, "Matricule *", matricule, "Nom *", nom, "Prénom *", prenom,
                        "Téléphone *", tel, "Filière / Département *", ratt),
                () -> {
                    if (a != null) {
                        fenetre.bib.modifierAdherent(a, nom.getText(), prenom.getText(), tel.getText(), ratt.getText());
                        return;
                    }
                    String m = matricule.getText().trim().toUpperCase();
                    fenetre.bib.inscrire("Étudiant".equals(type.getSelectedItem())
                            ? new Etudiant(m, nom.getText().trim(), prenom.getText().trim(), tel.getText().trim(), ratt.getText().trim())
                            : new Enseignant(m, nom.getText().trim(), prenom.getText().trim(), tel.getText().trim(), ratt.getText().trim()));
                });
    }

    @Override protected Iterable<Adherent> source() { return fenetre.bib.getAdherents(); }

    @Override protected Object[] ligne(Adherent a) {
        return new Object[]{a.getMatricule(), a.getNom(), a.getPrenom(), a.getTelephone(), a.getType(),
                a.getRattachement(), fenetre.bib.nombreEnCours(a) + " / " + a.getMaxEmprunts(),
                fenetre.bib.penalitesImpayees(a), a.isSuspendu() ? "Suspendu" : "Actif"};
    }
}
