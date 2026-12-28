package bibliotheque.metier;

public class Responsable extends Utilisateur {
    private static final long serialVersionUID = 1L;
    public Responsable(String login, String nom, String motDePasse) { super(login, nom, motDePasse); }
    @Override public String getRole() { return "Responsable de bibliothèque"; }
}
