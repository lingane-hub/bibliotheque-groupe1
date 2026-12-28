package bibliotheque.metier;

import java.io.Serializable;

public class Penalite implements Serializable {
    private static final long serialVersionUID = 1L;
    private final long joursRetard;
    private final long montant;
    private boolean payee;

    Penalite(long joursRetard, int tarifParJour) {
        this.joursRetard = joursRetard;
        this.montant = joursRetard * tarifParJour;
    }

    public long getJoursRetard() { return joursRetard; }
    public long getMontant() { return montant; }
    public boolean isPayee() { return payee; }
    public void payer() { payee = true; }
}
