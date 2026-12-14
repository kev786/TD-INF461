package Patrons_De_structuration.bridge.modifier;

public abstract class Forme {
    protected Couleur couleur;

    public Forme(Couleur couleur) {
        this.couleur = couleur;
    }

    public abstract void colorier();
}
