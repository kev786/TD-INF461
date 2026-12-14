package Patrons_De_structuration.bridge.modifier;

public class Triangle extends Forme {

    public Triangle(Couleur couleur) {
        super(couleur);
    }

    @Override
    public void colorier() {
        System.out.print("Triangle colorié en ");
        couleur.remplirCouleur();
    }

}
