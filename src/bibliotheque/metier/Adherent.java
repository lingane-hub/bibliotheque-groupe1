package bibliotheque.metier;

import java.io.Serializable;

/** Classe mère abstraite des adhérents. */
public abstract class Adherent implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String matricule;
    private String nom;
    private String prenom;
    private String telephone;
    private boolean suspendu;

    protected Adherent(String matricule, String nom, String prenom, String telephone) {
        this.matricule = matricule;
        modifier(nom, prenom, telephone);
    }

    public void modifier(String nom, String prenom, String telephone) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
    }

    public abstract int getMaxEmprunts();
    public abstract int getDureePret(Parametres parametres);
    public abstract String getType();
    /** Filière (étudiant) ou département (enseignant). */
    public abstract String getRattachement();
    public abstract void setRattachement(String rattachement);

    public String getMatricule() { return matricule; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getTelephone() { return telephone; }
    public boolean isSuspendu() { return suspendu; }
    public void setSuspendu(boolean suspendu) { this.suspendu = suspendu; }
    @Override public String toString() { return matricule + " - " + nom + " " + prenom; }
}
