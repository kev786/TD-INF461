# Exemple 1 — Adapter des composants de documents

## Ce qui a été réalisé

Le programme client `ServeurWeb` utilise l'interface commune `Document`
(`setContenu`, `dessine` et `imprime`).

- Dans `cour/`, `DocumentHtml` implémente directement cette interface.
  `DocumentPdf` est un adaptateur : il expose `Document` et traduit ses appels
  en appels aux méthodes spécifiques de `ComposantPdf`.
- Dans `modifier/`, le même principe est conservé et `DocumentWord` adapte
  `ComposantWord`. Le programme client peut ainsi utiliser HTML, PDF et Word
  avec la même interface.

## Compiler et exécuter

Depuis la racine du dépôt, avec un JDK installé :

**Version du cours :**

```sh
javac -d Patrons_De_structuration/build/exemple1-cour $(find Patrons_De_structuration/adapter/exemple_1/cour -name '*.java')
java -cp Patrons_De_structuration/build/exemple1-cour Patrons_De_structuration.adapter.exemple_1.cour.ServeurWeb
```

**Version modifiée :**

```sh
javac -d Patrons_De_structuration/build/exemple1-modifier $(find Patrons_De_structuration/adapter/exemple_1/modifier -name '*.java')
java -cp Patrons_De_structuration/build/exemple1-modifier Patrons_De_structuration.adapter.exemple_1.modifier.ServeurWeb
```

Les deux versions sont compilées dans des répertoires séparés, car elles
contiennent des classes portant les mêmes noms.