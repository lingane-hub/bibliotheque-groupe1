package bibliotheque.metier;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/** Compte d'accès à l'application. */
public abstract class Utilisateur implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String login;
    private final String nom;
    private final String empreinte;

    protected Utilisateur(String login, String nom, String motDePasse) {
        this.login = login;
        this.nom = nom;
        this.empreinte = hacher(login, motDePasse);
    }

    public boolean verifierMotDePasse(String motDePasse) {
        return empreinte.equals(hacher(login, motDePasse));
    }

    private static String hacher(String sel, String motDePasse) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] h = md.digest((sel + ":" + motDePasse).getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(h);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 indisponible", e);
        }
    }

    public abstract String getRole();
    public String getLogin() { return login; }
    public String getNom() { return nom; }
}
