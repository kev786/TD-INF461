# Patron Builder (Monteur)

## Principe

Le patron **Builder** (Monteur) permet de créer des objets complexes étape par étape à partir d'autres objets sources. Il sépare la construction d'un objet complexe de sa représentation, de sorte qu'un même processus de construction puisse créer différentes représentations.

### Participants :
1. **Produit (`Pizza`)** : l'objet complexe en cours de construction.
2. **MonteurAbstrait (`MonteurPizza`)** : interface ou classe abstraite définissant les étapes de construction des différentes parties du produit.
3. **MonteurConcret (`MonteurPizzaReine`, `MonteurPizzaPiquante`, etc.)** : implémente l'interface `MonteurPizza` pour construire et assembler les parties spécifiques du produit.
4. **Directeur (`Directeur`)** : pilote le processus de construction en appelant les étapes du monteur dans un ordre spécifique.
5. **Client (`Client`)** : crée le directeur et le monteur concret, puis récupère le produit fini.

## Contenu

| Dossier | Description |
|---------|-------------|
| `cours/` | Exemple du cours (Pizza Reine et Pizza Piquante) |
| `modifie/` | Exemple modifié (Ajout de la Pizza Végétarienne) |

## Compiler et exécuter

Depuis ce dossier (`Patrons_De_construction/Devoir_4/builder`) :

```bash
# Exemple du cours
javac -d out cours/*.java
java -cp out builder.cours.Client

# Exemple modifié
javac -d out modifie/*.java
java -cp out builder.modifie.Client
```
