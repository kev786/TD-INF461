package Patrons_De_structuration.adapter.exemple_2.modifie;

public class AdaptTrapeze implements Icarre {
    private final Trapeze trap;

    public AdaptTrapeze(Trapeze trap) {
        super();
        this.trap = trap;
    }

    @Override
    public float aire() {
        return trap.aire();
    }

    @Override
    public float perimetre() {
        return trap.perimetre();
    }

}
