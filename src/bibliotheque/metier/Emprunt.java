package bibliotheque.metier;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprunt implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int numero;
    private final Adherent adherent;
    private final Ouvrage ouvrage;
    private final LocalDate dateEmprunt;
    private final LocalDate dateRetourPrevue;
    private LocalDate dateRetourEffective;
    private Penalite penalite;

    Emprunt(int numero, Adherent adherent, Ouvrage ouvrage, LocalDate date, int duree) {
        this.numero = numero;
        this.adherent = adherent;
        this.ouvrage = ouvrage;
        this.dateEmprunt = date;
        this.dateRetourPrevue = date.plusDays(duree);
    }

    /** Clôture l'emprunt et crée la pénalité en cas de retard. */
    Penalite cloturer(LocalDate date, int tarifParJour) {
        if (date.isBefore(dateEmprunt)) {
            throw new RegleException("La date de retour précède la date d'emprunt.");
        }
        dateRetourEffective = date;
        long retard = joursRetard(date);
        if (retard > 0) penalite = new Penalite(retard, tarifParJour);
        ouvrage.setDisponible(true);
        return penalite;
    }

    public long joursRetard(LocalDate reference) {
        LocalDate fin = dateRetourEffective != null ? dateRetourEffective : reference;
        return Math.max(0, ChronoUnit.DAYS.between(dateRetourPrevue, fin));
    }

    public boolean isEnCours() { return dateRetourEffective == null; }
    public boolean isEnRetard(LocalDate jour) { return isEnCours() && jour.isAfter(dateRetourPrevue); }
    public int getNumero() { return numero; }
    public Adherent getAdherent() { return adherent; }
    public Ouvrage getOuvrage() { return ouvrage; }
    public LocalDate getDateEmprunt() { return dateEmprunt; }
    public LocalDate getDateRetourPrevue() { return dateRetourPrevue; }
    public LocalDate getDateRetourEffective() { return dateRetourEffective; }
    public Penalite getPenalite() { return penalite; }
}
