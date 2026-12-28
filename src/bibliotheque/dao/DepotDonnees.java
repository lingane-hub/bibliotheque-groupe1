package bibliotheque.dao;

import bibliotheque.metier.Bibliotheque;
import java.io.IOException;

/** Contrat de persistance. */
public interface DepotDonnees {
    Bibliotheque charger() throws IOException;
    void sauvegarder(Bibliotheque bibliotheque) throws IOException;
}
