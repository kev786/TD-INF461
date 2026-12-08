package cour;


public class Main {

    public static void main(String[] args) {

        Section document = new Section("Document", "");

        Paragraphe p1 = new Paragraphe(
            "Paragraphe 1", "", "Bonjour"
        );

        Paragraphe p2 = new Paragraphe(
            "Paragraphe 2", "", "Java"
        );

        Section chapitre = new Section("Chapitre 1", "");

        Paragraphe p3 = new Paragraphe(
            "Paragraphe 3", "", "Composite"
        );

        // Ajouter un paragraphe dans le chapitre
        chapitre.ajout(p3);

        // Ajouter des éléments dans le document
        document.ajout(p1);
        document.ajout(p2);
        document.ajout(chapitre);

        // Calculer la longueur totale
        System.out.println("Longueur : " + document.longueur());

        // Retirer le deuxième élément du document
        document.retrait(1);

        // Recalculer la longueur
        System.out.println("Après retrait : " + document.longueur());
    }
}

