# Patron de structuration : Bridge (Pont)

## Problème résolu

Bridge sépare une abstraction de son implémentation afin qu'elles puissent
évoluer indépendamment. Il est utile quand deux dimensions varient séparément :
ici, les formes et les couleurs. Sans cette séparation, il faudrait créer une
classe par combinaison (par exemple rectangle rouge, rectangle bleu, cercle
rouge, cercle bleu).

## Rôles dans cet exemple

- **Abstraction** : `Forme`, qui possède une référence vers une `Couleur` et
  déclare `colorier()`.
- **Abstractions raffinées** : `Rectagle` (orthographe présente dans le code)
  et `Cercle` dans les deux versions ; la version modifiée ajoute `Triangle`.
- **Implementor** : l'interface `Couleur`, qui déclare
  `remplirCouleur()`.
- **ConcreteImplementors** : `Rouge` et `Bleu` ; la version modifiée ajoute
  `Vert`.
- **Client** : `Client`, qui associe librement une forme à une couleur.

La méthode `colorier()` de chaque forme annonce la forme puis délègue le
remplissage à l'objet `Couleur` associé. Dans la version du cours, les exemples
combinent rectangle et cercle avec rouge et bleu. La version modifiée ajoute
le triangle et la couleur verte.

## Contenu et compilation

- [Diagramme du cours](./rapport/diagrammes/Cour.png)
- [Diagramme de la version modifiée](./rapport/diagrammes/modifier.png)

Commandes à lancer depuis la racine du dépôt, avec un JDK installé :

**Version du cours :**

```sh
javac -d build/bridge-cour $(find Patrons_De_structuration/bridge/cour -name '*.java')
java -cp build/bridge-cour Patrons_De_structuration.bridge.cour.Client
```

**Version modifiée :**

```sh
javac -d build/bridge-modifier $(find Patrons_De_structuration/bridge/modifier -name '*.java')
java -cp build/bridge-modifier Patrons_De_structuration.bridge.modifier.Client
```

Les deux versions sont compilées séparément. Cela évite de confondre les
classes qui portent les mêmes noms, mais appartiennent à des packages
différents.
