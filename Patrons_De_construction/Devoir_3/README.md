# Devoir 3 : Patron Singleton

INF461 : Principes et processus du logiciel.

Ce devoir porte sur le patron **Singleton**, étudié dans deux exemples vus en cours. Chaque exemple possède une version du cours et une version modifiée : le détail des classes et des changements est donné dans le [README du patron singleton](./singleton).

## Structure

| Dossier | Exemple | Idée |
|---------|---------|------|
| [singleton/exemple1](./singleton/exemple1) | Exemple simple | Une classe `Singleton` à instance unique, avec la méthode `getInstace()` |
| [singleton/exemple2](./singleton/exemple2) | Exemple avec paramètres | Deux surcharges de `getInstance()`, `clone()` bloquée et opérations sur `x` et `y` |

Chaque exemple contient :
- `cours/` : l'exemple vu en cours ;
- `modifie/` : l'exemple modifié (ajout d'opérations et d'attributs).

## Compiler et exécuter

Depuis le dossier `singleton` :

```bash
cd singleton

javac -d out exemple1/cours/*.java
java -cp out exemple1.cours.TestSingleton

javac -d out exemple1/modifie/*.java
java -cp out exemple1.modifie.TestSingleton

javac -d out exemple2/cours/*.java
java -cp out exemple2.cours.TestSingleton

javac -d out exemple2/modifie/*.java
java -cp out exemple2.modifie.TestSingleton
```

## Rapport

Le rapport PDF (code et analyse) est remis séparément sur le Drive du cours.
