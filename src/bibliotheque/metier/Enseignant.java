package bibliotheque.metier;

public class Enseignant extends Adherent {
    private static final long serialVersionUID = 1L;
    private String departement;

    public Enseignant(String matricule, String nom, String prenom, String telephone, String departement) {
        super(matricule, nom, prenom, telephone);
        this.departement = departement;
    }

    @Override public int getMaxEmprunts() { return 5; }
    @Override public int getDureePret(Parametres p) { return p.getDureeEnseignant(); }
    @Override public String getType() { return "Enseignant"; }
    @Override public String getRattachement() { return departement; }
    @Override public void setRattachement(String r) { departement = r; }
}
