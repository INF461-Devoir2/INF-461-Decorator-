# Patron Decorator (Décorateur)

Le projet représente une fenêtre qui affiche du texte dans une zone limitée. Des décorateurs ajoutent le défilement vertical et horizontal sans modifier la fenêtre de base. La variante ajoute le réglage de luminosité à la hausse et à la baisse.

## Organisation
- `src/main/java/inf461/decorator/cours` : fenêtre simple et décorateurs de défilement.
- `src/main/java/inf461/decorator/modifie` : défilement et réglage de luminosité.
- `diagrammes` : diagrammes Dia natifs et aperçus SVG.

## Compilation et exécution
Depuis ce dossier :
```bash
mvn clean compile
java -cp target/classes inf461.decorator.cours.Main
java -cp target/classes inf461.decorator.modifie.Main
```

Java 17 ou supérieur est requis.
