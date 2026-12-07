package Patrons_De_structuration.adapter.exemple_2.modifie;

public class Carre implements Icarre {
    private final float cote;

    public Carre(float cote) {
        super();
        this.cote = cote;
    }

    @Override
    public float aire() {
        return cote * cote;
    }

    @Override
    public float perimetre() {
        return 4 * cote;
    }

}
