package Patrons_De_structuration.Decorator.modifier;

public class FenetreSimple implements Fenetre {
    @Override
    public void dessiner() {
        System.out.println("Affichage de la fenêtre simple");
    }

    @Override
    public void decrire() {
        System.out.println("Ceci est une fenêtre simple");
    }
}
