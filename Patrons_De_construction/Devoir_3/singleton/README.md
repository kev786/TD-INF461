# Patron Singleton

## Principe

Le patron **Singleton** garantit qu'une classe n'a **qu'une seule instance** et fournit un point d'accès global à cette instance. Pour cela : le constructeur est **privé**, l'instance est stockée dans un attribut statique privé, et une méthode statique publique la renvoie (création à la première demande).

## Contenu

| Dossier | Description |
|---------|-------------|
| `exemple1/cours/` | `Singleton` (attributs `attribut1`, `attribut2`, méthodes `op1`, `op2`, `getInstace()`) et `TestSingleton` |
| `exemple1/modifie/` | Ajout de l'attribut `attribut3`, de `op3()` et de `afficher()` ; `op2()` est complétée |
| `exemple2/cours/` | `Singleton` (attributs `x`, `y`, deux constructeurs privés, `getInstance()`, `getInstance(int,int)`, `Somme`, `moyenne`, `affiche()`, `clone()` bloquée) et `TestSingleton` |
| `exemple2/modifie/` | Ajout de la méthode `Produit(int,int)` et vérification que les deux références pointent vers la même instance |

## Exemple 1

- **Cours** : `getInstace()` (orthographe du code source) crée l'instance si elle n'existe pas encore, puis la renvoie. `TestSingleton` l'appelle directement ou via une variable locale.
- **Modifié** : `op3()` calcule une moyenne dans le nouvel attribut `attribut3`, `op2()` affecte `attribut2`, et `afficher()` affiche les trois attributs. Le test appelle `op3()` puis `afficher()`.

## Exemple 2

- **Cours** : deux constructeurs privés (sans paramètre et avec `x`, `y`), deux surcharges de `getInstance()`, les méthodes `Somme()` et `moyenne()`, et `clone()` redéfinie pour lever `CloneNotSupportedException` (interdire la copie de l'instance).
- **Modifié** : ajout de `Produit(int,int)` ; le test affiche le produit et vérifie `s1 == s2`.

**Remarque sur l'exemple 2 :** le test appelle d'abord `getInstance()` (sans paramètre), ce qui crée l'instance avec `x = 0, y = 0`. Les appels suivants à `getInstance(8, 3)` et `getInstance(16, 19)` renvoient donc **la même instance** (d'où `Meme instance ? true`) : les valeurs 8, 3, 16 et 19 ne sont pas prises en compte.

## Compiler et exécuter

Depuis le dossier `singleton` :

```bash
javac -d out exemple1/cours/*.java
java -cp out exemple1.cours.TestSingleton

javac -d out exemple1/modifie/*.java
java -cp out exemple1.modifie.TestSingleton

javac -d out exemple2/cours/*.java
java -cp out exemple2.cours.TestSingleton

javac -d out exemple2/modifie/*.java
java -cp out exemple2.modifie.TestSingleton
```

