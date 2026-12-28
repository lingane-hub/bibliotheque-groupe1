package bibliotheque.metier;

/** Violation d'une règle de gestion ; le message est destiné à l'utilisateur. */
public class RegleException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public RegleException(String message) { super(message); }
}
