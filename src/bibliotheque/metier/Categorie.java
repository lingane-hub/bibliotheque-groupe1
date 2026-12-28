package bibliotheque.metier;

import java.io.Serializable;

/** Catégorie d'ouvrages. */
public class Categorie implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nom;

    public Categorie(String nom) { this.nom = nom; }
    public String getNom() { return nom; }
    @Override public String toString() { return nom; }
}
