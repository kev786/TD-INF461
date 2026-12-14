package Patrons_De_structuration.Decorator.modifier;

public class DecorateurDimLuminosite extends DecorateurFenetre {
    public DecorateurDimLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        fenetre.dessiner();
        System.out.println("Ajout d'un décorateur de luminosité");
    }

    @Override
    public void decrire() {
        fenetre.decrire();
        System.out.println("Ceci est une fenêtre avec un décorateur de luminosité");
    }

    void diminuerLuminosite() {
        System.out.println("Diminution de la luminosité");
    }

}
