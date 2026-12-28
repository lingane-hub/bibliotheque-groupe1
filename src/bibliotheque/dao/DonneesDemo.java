package bibliotheque.dao;

import bibliotheque.metier.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Données de test créées au premier lancement. */
final class DonneesDemo {
    private DonneesDemo() { }

    static Bibliotheque creer() {
        Bibliotheque b = new Bibliotheque();
        b.ajouterUtilisateur(new Bibliothecaire("biblio", "Bibliothécaire", "biblio123"));
        b.ajouterUtilisateur(new Responsable("resp", "Responsable", "resp123"));
        String[][] livres = {
            {"INF001", "Programmer en Java", "Claude Delannoy", "Informatique"},
            {"INF002", "UML 2 par la pratique", "Pascal Roques", "Informatique"},
            {"RES001", "Réseaux", "Andrew Tanenbaum", "Réseaux"},
            {"RES002", "Les réseaux", "Guy Pujolle", "Réseaux"},
            {"LIT001", "L'Enfant noir", "Camara Laye", "Littérature"},
            {"LIT002", "Une si longue lettre", "Mariama Bâ", "Littérature"},
            {"MAT001", "Algèbre linéaire", "Joseph Grifone", "Mathématiques"}};
        for (String[] l : livres) b.ajouterOuvrage(l[0], l[1], l[2], l[3]);
        b.inscrire(new Etudiant("ETU001", "Ouédraogo", "Awa", "70 00 00 01", "Réseaux"));
        b.inscrire(new Etudiant("ETU002", "Sawadogo", "Issouf", "70 00 00 02", "Génie logiciel"));
        b.inscrire(new Enseignant("ENS001", "Zongo", "Paul", "70 00 00 03", "Informatique"));

        List<Ouvrage> o = new ArrayList<>(b.getOuvrages());
        List<Adherent> a = new ArrayList<>(b.getAdherents());
        LocalDate j = LocalDate.now();
        b.retourner(b.emprunter(a.get(2), o.get(0), j.minusDays(60)), j.minusDays(40));
        b.emprunter(a.get(0), o.get(4), j.minusDays(5));
        b.retourner(b.emprunter(a.get(0), o.get(0), j.minusDays(35)), j.minusDays(15));
        b.emprunter(a.get(1), o.get(2), j.minusDays(20));   // en retard
        b.emprunter(a.get(2), o.get(1), j.minusDays(3));
        return b;
    }
}
