# Exemple Composite : document hiérarchique

Les deux versions représentent un document composé de sections et de
paragraphes. Le client traite la section et ses éléments avec le même type
abstrait `Texte`.

## Version du cours (`cour/`)

- `Texte` est le **Component** : il déclare `longueur()`, `ajout()` et
  `retrait()`.
- `Paragraphe` est une **feuille** : sa longueur est le nombre de caractères
  de son contenu.
- `Section` est le **Composite** : elle stocke des objets `Texte`, permet de
  les ajouter ou de les retirer, et additionne leurs longueurs, y compris
  celles des sous-sections.
- `Main` construit un document avec des paragraphes et un chapitre, affiche la
  longueur totale, retire un élément et affiche le nouveau total.

## Version modifiée (`modifie/`)

La structure est conservée et la feuille `ImageDocument` est ajoutée. Sa
méthode `longueur()` renvoie le produit de sa largeur et de sa hauteur. `Main`
insère l'image avec un paragraphe et une sous-section, puis la retire pour
illustrer la mise à jour du total.

## Compiler et exécuter

Les commandes suivantes sont à lancer depuis le dossier
`Patrons_De_structuration/composite`.

**Version du cours :**

```sh
javac -d out/cour $(find exemple/cour -name '*.java')
java -cp out/cour cour.Main
```

**Version modifiée :**

```sh
javac -d out/modifie $(find exemple/modifie -name '*.java')
java -cp out/modifie modifie.Main
```

Les deux versions sont compilées dans des répertoires séparés afin de ne pas
mélanger leurs classes.