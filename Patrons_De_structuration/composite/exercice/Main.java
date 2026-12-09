public class Main {

    public static void main(String[] args) {

        // Création du dossier principal
        Dossier documents = new Dossier("Documents");

        // Création des fichiers
        FichierTXT fichier1 = new FichierTXT("notes.txt");
        FichierPDF fichier2 = new FichierPDF("cours.pdf");

        // Création d'un sous-dossier
        Dossier travail = new Dossier("Travail");

        // Création d'un fichier dans le sous-dossier
        FichierTXT fichier3 = new FichierTXT("rapport.txt");

        // Ajouter le fichier dans le sous-dossier
        travail.ajouter(fichier3);

        // Ajouter les éléments dans le dossier principal
        documents.ajouter(fichier1);
        documents.ajouter(fichier2);
        documents.ajouter(travail);

        // Afficher le contenu du dossier principal
        System.out.println("=== CONTENU DES DOCUMENTS ===");
        documents.decrire();

        // Obtenir le deuxième élément
        System.out.println("\n=== DEUXIEME ELEMENT ===");
        ElementFichier element = documents.obtenir(1);
        element.decrire();

        // Supprimer le fichier PDF
        documents.supprimer(fichier2);

        // Afficher après suppression
        System.out.println("\n=== APRES SUPPRESSION ===");
        documents.decrire();
    }
}