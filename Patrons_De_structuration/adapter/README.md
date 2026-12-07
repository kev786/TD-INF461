# Patron de structuration : Adaptateur (Adapter)

## Problème résolu

L'adaptateur permet d'utiliser une classe existante lorsque son interface ne
correspond pas à celle attendue par le programme. Sans lui, il faudrait
modifier cette classe, réécrire son code ou ajouter des conditions spécifiques
dans le client. L'adaptateur joue le rôle d'intermédiaire : il expose
l'interface attendue et traduit les appels vers l'interface du composant
existant.

## Ce qui a été réalisé

Les exemples Java illustrent deux usages du patron :

- **Documents** ([exemple 1](./exemple_1/README.md)) : `DocumentPdf` et
  `DocumentWord` exposent l'interface `Document` et délèguent les opérations
  aux composants PDF et Word. La version modifiée ajoute la prise en charge de
  Word sans changer le programme client.
- **Formes** ([exemple 2](./exemple_2/README.md)) : `AdaptRectangle` permet
  d'utiliser un rectangle à travers l'interface `Icarre`. La version modifiée
  ajoute `AdaptTrapeze` pour adapter également un trapèze.

Dans les deux cas, l'adaptateur contient une référence vers l'objet adapté et
traduit ou relaie les appels. Les détails et les commandes de compilation de
chaque version sont dans les README des exemples.

## Compilation

Les commandes sont fournies dans les README suivants :

- [Exemple 1 : documents](./exemple_1/README.md)
- [Exemple 2 : formes](./exemple_2/README.md)

Elles compilent les fichiers d'une seule version à la fois, dans des dossiers
distincts sous `Patrons_De_structuration/build/`.