package Patrons_De_structuration.Decorator.modifier;

public class DecorateurBordure extends DecorateurFenetre {
    public DecorateurBordure(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        fenetre.dessiner();
        ajouterBordure();
    }

    private void ajouterBordure() {
        System.out.println("Ajout d'une bordure à la fenêtre.");
    }

    @Override
    public void decrire() {
        fenetre.decrire();
        System.out.println("Cette fenêtre a une bordure.");
    }
    

}
