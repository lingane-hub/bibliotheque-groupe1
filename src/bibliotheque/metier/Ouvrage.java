package bibliotheque.metier;

import java.io.Serializable;

public class Ouvrage implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String code;
    private String titre;
    private String auteur;
    private Categorie categorie;
    private boolean disponible = true;

    public Ouvrage(String code, String titre, String auteur, Categorie categorie) {
        this.code = code;
        modifier(titre, auteur, categorie);
    }

    public void modifier(String titre, String auteur, Categorie categorie) {
        this.titre = titre;
        this.auteur = auteur;
        this.categorie = categorie;
    }

    public String getCode() { return code; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public Categorie getCategorie() { return categorie; }
    public boolean isDisponible() { return disponible; }
    void setDisponible(boolean disponible) { this.disponible = disponible; }
    @Override public String toString() { return code + " - " + titre; }
}
