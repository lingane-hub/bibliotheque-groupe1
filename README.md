# Gestion d'une bibliothèque universitaire (Groupe 1)

Application de bureau Java (Swing), IST, COO et Programmation Java, 2026-2027.

## Prérequis
JDK 11 ou supérieur.

## Compiler et lancer (depuis la racine du projet)
Windows : double-cliquer sur `lancer.bat`
Linux / macOS : `sh lancer.sh`

## Comptes de test
| Rôle | Identifiant | Mot de passe |
|---|---|---|
| Bibliothécaire | biblio | biblio123 |
| Responsable | resp | resp123 |

Les données sont enregistrées dans `donnees/bibliotheque.dat` et créées au premier lancement
(supprimer ce fichier pour réinitialiser).

## Organisation
- `bibliotheque.ui` : interfaces graphiques
- `bibliotheque.metier` : classes métier et règles de gestion
- `bibliotheque.dao` : persistance
- `docs/diagrammes` : sources PlantUML et images
