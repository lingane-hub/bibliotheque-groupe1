package bibliotheque.dao;

import bibliotheque.metier.Bibliotheque;
import java.io.*;
import java.nio.file.*;

/** Persistance par sérialisation Java dans un fichier. */
public class DepotFichier implements DepotDonnees {
    private final Path fichier;

    public DepotFichier(Path fichier) { this.fichier = fichier; }

    @Override
    public Bibliotheque charger() throws IOException {
        if (!Files.exists(fichier)) {
            Bibliotheque b = DonneesDemo.creer();
            sauvegarder(b);
            return b;
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(fichier))) {
            return (Bibliotheque) in.readObject();
        } catch (ClassNotFoundException | ClassCastException e) {
            throw new IOException("Fichier de données incompatible : " + fichier, e);
        }
    }

    @Override
    public void sauvegarder(Bibliotheque bibliotheque) throws IOException {
        Path dossier = fichier.toAbsolutePath().getParent();
        Files.createDirectories(dossier);
        // Écriture dans un fichier temporaire puis remplacement : évite un fichier tronqué.
        Path temp = dossier.resolve(fichier.getFileName() + ".tmp");
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temp))) {
            out.writeObject(bibliotheque);
        }
        Files.move(temp, fichier, StandardCopyOption.REPLACE_EXISTING);
    }
}
