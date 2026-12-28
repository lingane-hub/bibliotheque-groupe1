package bibliotheque.metier;

public class Etudiant extends Adherent {
    private static final long serialVersionUID = 1L;
    private String filiere;

    public Etudiant(String matricule, String nom, String prenom, String telephone, String filiere) {
        super(matricule, nom, prenom, telephone);
        this.filiere = filiere;
    }

    @Override public int getMaxEmprunts() { return 3; }
    @Override public int getDureePret(Parametres p) { return p.getDureeEtudiant(); }
    @Override public String getType() { return "Étudiant"; }
    @Override public String getRattachement() { return filiere; }
    @Override public void setRattachement(String r) { filiere = r; }
}
