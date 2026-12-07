# Exemple 2 — Adapter des formes

## Ce qui a été réalisé

Le programme client travaille avec l'interface `Icarre`, qui définit les
opérations `aire()` et `perimetre()`.

- Dans `cour/`, `Carre` implémente directement `Icarre`. `AdaptRectangle`
  enveloppe un `Rectangle` et expose ses calculs sous cette interface.
- Dans `modifie/`, l'exemple conserve ces classes et ajoute `Trapeze` ainsi que
  `AdaptTrapeze`. Le programme peut donc calculer l'aire et le périmètre du
  carré, du rectangle et du trapèze en utilisant la même interface.

## Compiler et exécuter

Depuis la racine du dépôt, avec un JDK installé :

**Version du cours :**

```sh
javac -d Patrons_De_structuration/build/exemple2-cour $(find Patrons_De_structuration/adapter/exemple_2/cour -name '*.java')
java -cp Patrons_De_structuration/build/exemple2-cour Patrons_De_structuration.adapter.exemple_2.cour.Programme
```

**Version modifiée :**

```sh
javac -d Patrons_De_structuration/build/exemple2-modifie $(find Patrons_De_structuration/adapter/exemple_2/modifie -name '*.java')
java -cp Patrons_De_structuration/build/exemple2-modifie Patrons_De_structuration.adapter.exemple_2.modifie.Programme
```

Les deux versions sont compilées séparément pour éviter de mélanger leurs
classes.