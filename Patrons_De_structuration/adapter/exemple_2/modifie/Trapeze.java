package Patrons_De_structuration.adapter.exemple_2.modifie;

public class Trapeze {
    private final float grandebase;

    private final float petitebase;
    private final float hauteur;
    private final float cote1;
    private final float cote2;

    public Trapeze(float grandebase, float petitebase, float hauteur, float cote1, float cote2) {
        super();
        this.grandebase = grandebase;
        this.petitebase = petitebase;
        this.hauteur = hauteur;
        this.cote1 = cote1;
        this.cote2 = cote2;
    }

    public float aire() {
        return (grandebase + petitebase) * hauteur / 2;
    }

    public float perimetre() {
        return grandebase + petitebase + cote1 + cote2;
    }

}
