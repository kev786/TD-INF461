package Patrons_De_structuration.adapter.exemple_1.modifier;

public class ComposantWord {

    public int wordDefinirTexte(String texte) {
        System.out.println("Word : définition du contenu : " + texte);
        return 1;
    }

    public int wordAfficherDocument() {
        System.out.println("Word : affichage du document");
        return 1;
    }

    public int wordEnvoyerImprimante(){
        System.out.println("Word : envoi vers l'imprimante");
        return 1;
    }
}
