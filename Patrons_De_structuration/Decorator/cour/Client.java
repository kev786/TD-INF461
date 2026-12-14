package Patrons_De_structuration.Decorator.cour;

public class Client {

    public static void main(String[] args) {

        // Création de la fenêtre initiale
        Fenetre fenetre = new FenetreSimple();

        // Ajout du curseur vertical
        fenetre = new DecorateurCurseurVertical(fenetre);

        // Ajout du curseur horizontal
        fenetre = new DecorateurCurseurHorizontal(fenetre);

        // Augmentation de la luminosité
        fenetre = new DecorateurDimLuminosite(fenetre);

        // Diminution de la luminosité
        fenetre = new DecorateurDimLuminosite(fenetre);

        // Affichage final
        fenetre.dessiner();

        System.out.println("--------------------");

        fenetre.decrire();
    }
}