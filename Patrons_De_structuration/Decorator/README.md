# Patron de structuration : Decorator (Décorateur)

## Problème résolu

Decorator permet d'ajouter des responsabilités à un objet sans modifier sa
classe. Un décorateur implémente la même interface que l'objet qu'il enveloppe,
conserve une référence vers celui-ci et ajoute un comportement avant ou après
la délégation. Plusieurs décorateurs peuvent être empilés pour composer des
fonctionnalités à l'exécution.

## Rôles dans cet exemple

- **Component** : `Fenetre`, l'interface commune avec `dessiner()` et
  `decrire()`.
- **ConcreteComponent** : `FenetreSimple`, la fenêtre de base.
- **Decorator** : `DecorateurFenetre`, classe abstraite qui implémente
  `Fenetre` et conserve la fenêtre décorée.
- **ConcreteDecorators** : les décorateurs de luminosité et de curseur de la
  version du cours ; la version modifiée ajoute `DecorateurZoom` et
  `DecorateurBordure`.
- **Client** : `Client`, qui enveloppe successivement la fenêtre avec les
  décorateurs choisis.

Chaque décorateur appelle d'abord l'opération de l'objet enveloppé, puis
ajoute son propre affichage ou comportement. La version du cours empile le
curseur vertical, le curseur horizontal et deux instances de
`DecorateurDimLuminosite`. Malgré les commentaires du client, il n'empile pas
`DecorateurAgLuminosite`. La version modifiée ajoute en plus le zoom et la
bordure.

## Contenu et compilation

- [Diagramme du cours](./rapport/diagrammes/cour.png)
- [Diagramme de la version modifiée](./rapport/diagrammes/modifier.png)

Commandes à lancer depuis la racine du dépôt, avec un JDK installé :

**Version du cours :**

```sh
javac -d build/decorator-cour $(find Patrons_De_structuration/Decorator/cour -name '*.java')
java -cp build/decorator-cour Patrons_De_structuration.Decorator.cour.Client
```

**Version modifiée :**

```sh
javac -d build/decorator-modifier $(find Patrons_De_structuration/Decorator/modifier -name '*.java')
java -cp build/decorator-modifier Patrons_De_structuration.Decorator.modifier.Client
```

Les deux versions sont compilées dans des répertoires séparés pour ne pas
mélanger leurs classes homonymes.
