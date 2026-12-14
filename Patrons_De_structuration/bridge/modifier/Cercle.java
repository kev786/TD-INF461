package Patrons_De_structuration.bridge.modifier;

public class Cercle extends Forme {

    public Cercle(Couleur couleur) {
        super(couleur);
    }

    @Override
    public void colorier() {
        System.out.print("Cercle colorié en ");
        couleur.remplirCouleur();
    }

}
