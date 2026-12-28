package bibliotheque.metier;

import java.io.Serializable;

/** Paramètres modifiables par le responsable. */
public class Parametres implements Serializable {
    private static final long serialVersionUID = 1L;
    private int dureeEtudiant = 14;
    private int dureeEnseignant = 30;
    private int penaliteParJour = 100;

    public void modifier(int dureeEtudiant, int dureeEnseignant, int penaliteParJour) {
        if (dureeEtudiant < 1 || dureeEnseignant < 1 || penaliteParJour < 0) {
            throw new RegleException("Les durées doivent être d'au moins 1 jour et la pénalité positive ou nulle.");
        }
        this.dureeEtudiant = dureeEtudiant;
        this.dureeEnseignant = dureeEnseignant;
        this.penaliteParJour = penaliteParJour;
    }

    public int getDureeEtudiant() { return dureeEtudiant; }
    public int getDureeEnseignant() { return dureeEnseignant; }
    public int getPenaliteParJour() { return penaliteParJour; }
}
