package Patrons_De_structuration.Decorator.modifier;

public class DecorateurCurseurVertical extends DecorateurFenetre {
    public DecorateurCurseurVertical(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        fenetre.dessiner();
        System.out.println("Ajout d'un curseur vertical");
    }

    @Override
    public void decrire() {
        fenetre.decrire();
        System.out.println("Ceci est une fenêtre avec un curseur vertical");
    }

    void dessinerCurseurVertical() {
        System.out.println("Affichage du curseur vertical");
    }

}
