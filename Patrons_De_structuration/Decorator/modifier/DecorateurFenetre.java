package Patrons_De_structuration.Decorator.modifier;

public abstract class DecorateurFenetre implements Fenetre {
    protected Fenetre fenetre;

    public DecorateurFenetre(Fenetre fenetre) {
        this.fenetre = fenetre;
    }
}
