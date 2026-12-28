package bibliotheque.ui;

import bibliotheque.metier.*;
import java.time.LocalDate;
import javax.swing.*;

/** Emprunts en cours, en retard ou historique d'un adhérent. */
class PanneauEmprunts extends PanneauListe<Emprunt> {
    private final JComboBox<String> vue = new JComboBox<>(new String[]{"En cours", "En retard", "Historique d'un adhérent"});
    private final JComboBox<Adherent> adherent = new JComboBox<>();

    PanneauEmprunts(FenetrePrincipale f) {
        super(f, "N°", "Adhérent", "Ouvrage", "Emprunté le", "Retour prévu", "Rendu le", "Retard (j)", "Pénalité (FCFA)");
        barre.add(new JLabel("Affichage :"));
        barre.add(vue);
        barre.add(adherent);
        vue.addActionListener(e -> rafraichir());
        adherent.addActionListener(e -> { if (vue.getSelectedIndex() == 2) rafraichir(); });
        bouton("Nouvel emprunt", this::emprunter);
        bouton("Enregistrer le retour", () -> retourner(selection()));
    }

    private void emprunter() {
        JComboBox<Adherent> a = new JComboBox<>(fenetre.bib.getAdherents().toArray(new Adherent[0]));
        JComboBox<Ouvrage> o = new JComboBox<>(fenetre.bib.getOuvrages().stream()
                .filter(Ouvrage::isDisponible).toArray(Ouvrage[]::new));
        if (a.getItemCount() == 0 || o.getItemCount() == 0) {
            throw new RegleException("Aucun adhérent ou aucun ouvrage disponible.");
        }
        JTextField date = new JTextField(LocalDate.now().format(Ui.DATE));
        Ui.formulaire(this, "Nouvel emprunt",
                Ui.grille("Adhérent", a, "Ouvrage disponible", o, "Date (jj/mm/aaaa)", date),
                () -> fenetre.bib.emprunter((Adherent) a.getSelectedItem(), (Ouvrage) o.getSelectedItem(),
                        Ui.lireDate(date.getText())));
    }

    private void retourner(Emprunt e) {
        if (!e.isEnCours()) throw new RegleException("Cet emprunt est déjà clôturé.");
        JTextField date = new JTextField(LocalDate.now().format(Ui.DATE), 12);
        Ui.formulaire(this, "Retour de « " + e.getOuvrage().getTitre() + " »",
                Ui.grille("Date de retour", date), () -> {
                    Penalite p = fenetre.bib.retourner(e, Ui.lireDate(date.getText()));
                    Ui.info(this, p == null ? "Retour enregistré, dans les délais."
                            : "Retard de " + p.getJoursRetard() + " jour(s) : pénalité de " + p.getMontant() + " FCFA.");
                });
    }

    @Override void rafraichir() {
        Object choisi = adherent.getSelectedItem();
        if (adherent.getItemCount() != fenetre.bib.getAdherents().size()) {
            adherent.setModel(new DefaultComboBoxModel<>(fenetre.bib.getAdherents().toArray(new Adherent[0])));
            if (choisi != null) adherent.setSelectedItem(choisi);
        }
        adherent.setVisible(vue.getSelectedIndex() == 2);
        super.rafraichir();
    }

    @Override protected Iterable<Emprunt> source() {
        if (vue.getSelectedIndex() == 0) return fenetre.bib.empruntsEnCours();
        if (vue.getSelectedIndex() == 1) return fenetre.bib.empruntsEnRetard();
        return fenetre.bib.historique((Adherent) adherent.getSelectedItem());
    }

    @Override protected Object[] ligne(Emprunt e) {
        Penalite p = e.getPenalite();
        return new Object[]{e.getNumero(), e.getAdherent(), e.getOuvrage(), e.getDateEmprunt().format(Ui.DATE),
                e.getDateRetourPrevue().format(Ui.DATE),
                e.isEnCours() ? "-" : e.getDateRetourEffective().format(Ui.DATE),
                e.joursRetard(LocalDate.now()),
                p == null ? "-" : p.getMontant() + (p.isPayee() ? " (payée)" : " (impayée)")};
    }
}
