# Devoir 4 : Patron Builder (Monteur)

INF461 : Principes et processus du logiciel.

Ce devoir porte sur le patron **Builder**, étudié à travers l'exemple de fabrication de pizzas vu en cours, ainsi qu'une version modifiée avec l'ajout d'un nouveau type de pizza.

## Structure

| Dossier | Description |
|---------|-------------|
| [builder/cours](./builder/cours) | Exemple du cours : fabrication de pizzas (Reine et Piquante) |
| [builder/modifie](./builder/modifie) | Exemple modifié : ajout de la pizza Végétarienne |

## Compiler et exécuter

Depuis le dossier `builder` (`Patrons_De_construction/Devoir_4/builder`) :

```bash
javac -d out cours/*.java
java -cp out builder.cours.Client

javac -d out modifie/*.java
java -cp out builder.modifie.Client
```

## Rapport

Le rapport PDF (diagrammes de classes, code et analyse) est remis séparément sur le Drive du cours.
