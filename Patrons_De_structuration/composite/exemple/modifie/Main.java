package modifie;


public class Main {

    public static void main(String[] args) {

        Section document = new Section("Document", "");

        Paragraphe p1 = new Paragraphe(
            "Introduction", "", "Bonjour tout le monde"
        );

        ImageDocument image = new ImageDocument(
            "Illustration", "", 100, 200
        );

        Section chapitre = new Section("Chapitre 1", "");

        Paragraphe p2 = new Paragraphe(
            "Présentation", "", "Le patron Composite"
        );

        // Ajouter le paragraphe dans le chapitre
        chapitre.ajout(p2);

        // Ajouter les éléments dans le document
        document.ajout(p1);
        document.ajout(image);
        document.ajout(chapitre);

        // Calculer la longueur totale
        System.out.println("Longueur : " + document.longueur());

        // Retirer l'image (indice 1)
        document.retrait(1);

        // Recalculer
        System.out.println("Après retrait : " + document.longueur());
    }
}
