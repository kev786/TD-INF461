package Patrons_De_structuration.bridge.modifier;

public class Rectagle extends Forme {

    public Rectagle(Couleur couleur) {
        super(couleur);
    }

    @Override
    public void colorier() {
        System.out.print("Rectangle colorié en ");
        couleur.remplirCouleur();
    }

}
