package Patrons_De_structuration.adapter.exemple_1.modifier;

public class ComposantPdf {

    public int pdfFixeContenu(String contenu) {
        System.out.println("PDF : définition du contenu : " + contenu);
        return 1;
    }

    public int pdfPrepareAffichage() {
        System.out.println("PDF : préparation de l'affichage");
        return 1;
    }

    public int pdfRafraichir() {
        System.out.println("PDF : rafraîchissement");
        return 1;
    }

    public int pdfTermineAffichage() {
        System.out.println("PDF : fin de l'affichage");
        return 1;
    }

    public int pdfEnvoieImprimante() {
        System.out.println("PDF : envoi vers l'imprimante");
        return 1;
    }
}