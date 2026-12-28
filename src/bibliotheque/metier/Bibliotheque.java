package bibliotheque.metier;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/** Façade métier : regroupe les données et fait respecter les règles de gestion. */
public class Bibliotheque implements Serializable {
    private static final long serialVersionUID = 1L;
    private final List<Utilisateur> utilisateurs = new ArrayList<>();
    private final List<Categorie> categories = new ArrayList<>();
    private final Map<String, Ouvrage> ouvrages = new LinkedHashMap<>();
    private final Map<String, Adherent> adherents = new LinkedHashMap<>();
    private final List<Emprunt> emprunts = new ArrayList<>();
    private final Parametres parametres = new Parametres();
    private int prochainNumero = 1;

    public Utilisateur authentifier(String login, String motDePasse) {
        return utilisateurs.stream()
                .filter(u -> u.getLogin().equals(login) && u.verifierMotDePasse(motDePasse))
                .findFirst()
                .orElseThrow(() -> new RegleException("Identifiant ou mot de passe incorrect."));
    }

    public void ajouterUtilisateur(Utilisateur u) { utilisateurs.add(u); }

    public Categorie categorie(String nom) {
        String n = obligatoire(nom, "Catégorie");
        for (Categorie c : categories) {
            if (c.getNom().equalsIgnoreCase(n)) return c;
        }
        Categorie c = new Categorie(n);
        categories.add(c);
        return c;
    }

    // ---------- Ouvrages ----------
    public void ajouterOuvrage(String code, String titre, String auteur, String categorie) {
        String cle = obligatoire(code, "Code").toUpperCase();
        if (ouvrages.containsKey(cle)) throw new RegleException("Le code " + cle + " existe déjà.");
        String t = obligatoire(titre, "Titre");
        String a = obligatoire(auteur, "Auteur");
        ouvrages.put(cle, new Ouvrage(cle, t, a, categorie(categorie)));
    }

    public void modifierOuvrage(Ouvrage o, String titre, String auteur, String categorie) {
        String t = obligatoire(titre, "Titre");
        String a = obligatoire(auteur, "Auteur");
        o.modifier(t, a, categorie(categorie));
    }

    public void supprimerOuvrage(Ouvrage o) {
        if (!o.isDisponible()) throw new RegleException("Impossible de supprimer un ouvrage emprunté.");
        ouvrages.remove(o.getCode());
    }

    // ---------- Adhérents ----------
    public void inscrire(Adherent a) {
        obligatoire(a.getMatricule(), "Matricule");
        verifierIdentite(a.getNom(), a.getPrenom(), a.getTelephone(), a.getRattachement());
        if (adherents.containsKey(a.getMatricule().toUpperCase())) {
            throw new RegleException("Ce matricule est déjà inscrit.");
        }
        adherents.put(a.getMatricule().toUpperCase(), a);
    }

    public void modifierAdherent(Adherent a, String nom, String prenom, String tel, String rattachement) {
        verifierIdentite(nom, prenom, tel, rattachement);
        a.modifier(nom.trim(), prenom.trim(), tel.trim());
        a.setRattachement(rattachement.trim());
    }

    private void verifierIdentite(String nom, String prenom, String tel, String rattachement) {
        obligatoire(nom, "Nom");
        obligatoire(prenom, "Prénom");
        obligatoire(rattachement, "Filière / Département");
        if (!obligatoire(tel, "Téléphone").matches("\\+?[0-9 ]{8,18}")) {
            throw new RegleException("Téléphone invalide (au moins 8 chiffres).");
        }
    }

    // ---------- Emprunts ----------
    public Emprunt emprunter(Adherent a, Ouvrage o, LocalDate date) {
        verifierDate(date);
        if (a.isSuspendu()) throw new RegleException("Cet adhérent est suspendu.");
        if (penalitesImpayees(a) > 0) {
            throw new RegleException("Pénalités impayées : " + penalitesImpayees(a) + " FCFA.");
        }
        if (empruntsEnRetard().stream().anyMatch(e -> e.getAdherent() == a)) {
            throw new RegleException("Cet adhérent a un ouvrage en retard à rendre.");
        }
        if (nombreEnCours(a) >= a.getMaxEmprunts()) {
            throw new RegleException("Nombre maximal d'emprunts atteint (" + a.getMaxEmprunts() + ").");
        }
        if (!o.isDisponible()) throw new RegleException("Cet ouvrage est déjà emprunté.");
        if (emprunts.stream().anyMatch(x -> x.getOuvrage() == o && x.getDateRetourEffective().isAfter(date))) {
            throw new RegleException("À cette date, l'ouvrage n'avait pas encore été rendu.");
        }
        Emprunt e = new Emprunt(prochainNumero++, a, o, date, a.getDureePret(parametres));
        o.setDisponible(false);
        emprunts.add(e);
        return e;
    }

    /** @return la pénalité créée, ou null si le retour est dans les délais. */
    public Penalite retourner(Emprunt e, LocalDate date) {
        verifierDate(date);
        if (!e.isEnCours()) throw new RegleException("Cet emprunt est déjà clôturé.");
        return e.cloturer(date, parametres.getPenaliteParJour());
    }

    private void verifierDate(LocalDate date) {
        if (date.isAfter(LocalDate.now())) throw new RegleException("La date ne peut pas être dans le futur.");
    }

    public long penalitesImpayees(Adherent a) {
        return emprunts.stream()
                .filter(e -> e.getAdherent() == a && e.getPenalite() != null && !e.getPenalite().isPayee())
                .mapToLong(e -> e.getPenalite().getMontant()).sum();
    }

    public void payerPenalites(Adherent a) {
        if (penalitesImpayees(a) == 0) throw new RegleException("Aucune pénalité impayée.");
        historique(a).stream().filter(e -> e.getPenalite() != null).forEach(e -> e.getPenalite().payer());
    }

    public long nombreEnCours(Adherent a) {
        return emprunts.stream().filter(e -> e.getAdherent() == a && e.isEnCours()).count();
    }

    public List<Emprunt> empruntsEnCours() {
        return emprunts.stream().filter(Emprunt::isEnCours).collect(Collectors.toList());
    }

    public List<Emprunt> empruntsEnRetard() {
        LocalDate jour = LocalDate.now();
        return emprunts.stream().filter(e -> e.isEnRetard(jour)).collect(Collectors.toList());
    }

    public List<Emprunt> historique(Adherent a) {
        return emprunts.stream().filter(e -> e.getAdherent() == a).collect(Collectors.toList());
    }

    /** Ouvrages classés par nombre d'emprunts décroissant. */
    public List<Map.Entry<Ouvrage, Long>> ouvragesLesPlusEmpruntes(int limite) {
        return emprunts.stream()
                .collect(Collectors.groupingBy(Emprunt::getOuvrage, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<Ouvrage, Long>comparingByValue().reversed())
                .limit(limite).collect(Collectors.toList());
    }

    private static String obligatoire(String valeur, String champ) {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new RegleException("Le champ « " + champ + " » est obligatoire.");
        }
        return valeur.trim();
    }

    public Collection<Ouvrage> getOuvrages() { return ouvrages.values(); }
    public Collection<Adherent> getAdherents() { return adherents.values(); }
    public List<Categorie> getCategories() { return categories; }
    public Parametres getParametres() { return parametres; }
}
