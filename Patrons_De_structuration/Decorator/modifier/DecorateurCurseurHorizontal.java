package Patrons_De_structuration.Decorator.modifier;

public class DecorateurCurseurHorizontal extends DecorateurFenetre {
    public DecorateurCurseurHorizontal(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        fenetre.dessiner();
        System.out.println("Ajout d'un curseur horizontal");
    }

    @Override
    public void decrire() {
        fenetre.decrire();
        System.out.println("Cette fenêtre a un curseur horizontal");
    }

    void dessinerCurseurHorizontal() {
        System.out.println("Affichage du curseur horizontal");
    }

}
