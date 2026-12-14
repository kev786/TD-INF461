package Patrons_De_structuration.Decorator.modifier;

public class DecorateurAgLuminosite extends DecorateurFenetre {
    public DecorateurAgLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        fenetre.dessiner();
        System.out.println("Ajout de la luminosité à la fenêtre");
    }

    @Override
    public void decrire() {
        fenetre.decrire();
        System.out.println("Cette fenêtre a une luminosité améliorée");
    }

    void augmenterLuminosite() {
        System.out.println("Augmentation de la luminosité");
    }

}
