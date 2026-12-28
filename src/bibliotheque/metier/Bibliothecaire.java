package bibliotheque.metier;

public class Bibliothecaire extends Utilisateur {
    private static final long serialVersionUID = 1L;
    public Bibliothecaire(String login, String nom, String motDePasse) { super(login, nom, motDePasse); }
    @Override public String getRole() { return "Bibliothécaire"; }
}
