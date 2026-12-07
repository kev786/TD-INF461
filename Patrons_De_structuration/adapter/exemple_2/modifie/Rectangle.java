package Patrons_De_structuration.adapter.exemple_2.modifie;

public class Rectangle {
    private final float longueur;
    private final float largeur;

    public Rectangle(float longueur, float largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public float aire() {
        return longueur * largeur;
    }

    public float perimetre() {
        return 2 * (longueur + largeur);
    }
}

