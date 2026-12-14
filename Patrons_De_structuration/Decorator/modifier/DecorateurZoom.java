package Patrons_De_structuration.Decorator.modifier;

public class DecorateurZoom extends DecorateurFenetre {
    public DecorateurZoom(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        fenetre.dessiner();
        System.out.println("Ajout du zoom");
    }

    @Override
    public void decrire() {
        fenetre.decrire();
        System.out.println("Ajout de la description du zoom");
    }

    void zoomer() {
        System.out.println("Zoom avant");
    }

}
