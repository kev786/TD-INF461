# Patrons de structuration

Les patrons de structuration décrivent comment organiser et assembler des
classes ou des objets pour former des structures plus grandes. Ils aident à
clarifier les relations entre les composants et à rendre le code plus facile à
faire évoluer, sans imposer une seule manière de construire les objets.

Ce dossier présente les patrons **Adaptateur (Adapter)** et **Composite**.
Adapter fait collaborer des composants dont les interfaces sont incompatibles ;
Composite permet de représenter des hiérarchies en traitant uniformément les
éléments simples et leurs compositions.

## Contenu

- [Adaptateur (Adapter)](./adapter/README.md) : explication du patron et des
  exemples Java.
- [Composite](./composite/README.md) : explication du patron et des exemples
  Java.
- [Rapport combiné](./generer_rapport_dev1.py) : script qui génère le PDF
  Adapter et Composite avec l'exercice sur le système de fichiers.
- PDF généré : `dev1-patron_De_Structuration-KOUAWA_BOUDA_RYAN_KEVIN_23U2557.pdf`.
- [Générateur du rapport Dev2](./generer_rapport_dev2.py) : script qui génère le
  PDF Decorator et Bridge.

## Rapport combiné

Depuis ce dossier, installez ReportLab si nécessaire avec
`python3 -m pip install reportlab`, puis lancez
`python3 generer_rapport_dev1.py`. Le PDF est créé dans ce dossier.

Les commandes de compilation et d'exécution des exemples Java sont indiquées
dans les README de chaque patron.