# Patron de structuration : Composite

## Problème résolu

Le patron Composite organise des objets en structures arborescentes et permet
au client de manipuler uniformément les objets simples (feuilles) et les
compositions d'objets (composites). Le client utilise une interface commune
sans avoir à distinguer chaque élément ou chaque niveau de la hiérarchie.

## Participants dans cet exemple

- **Component** : `Texte`, classe abstraite qui définit l'opération commune
  `longueur()` et les opérations de gestion des sous-éléments.
- **Leaf** : `Paragraphe` calcule la longueur de son contenu. Dans la version
  modifiée, `ImageDocument` est une autre feuille et calcule une longueur à
  partir de ses dimensions.
- **Composite** : `Section` conserve une liste de `Texte`, permet d'ajouter et
  de retirer des éléments, puis additionne récursivement leurs longueurs.
- **Client** : `Main` construit la hiérarchie et appelle `longueur()` et
  `retrait()` sur une section.

Les feuilles ne contiennent pas d'enfants : les méthodes d'ajout et de retrait
héritées de `Texte` signalent cette utilisation invalide avec
`UnsupportedOperationException`.

## Exemples et rapport

- [Exemples Java et commandes de compilation](./exemple/README.md)
- [Rapport PDF et script de génération](./rapport/)

Le rapport présente l'exemple du cours, l'ajout d'une feuille
`ImageDocument`, les rôles des participants et les limites du modèle.
