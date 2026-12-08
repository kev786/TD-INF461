package modifie;

public class ImageDocument extends Texte {

    private final int largeur;
    private final int hauteur;

    public ImageDocument(String titre, String preambule,
                         int largeur, int hauteur) {
        super(titre, preambule);
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    @Override
    public int longueur() {
        return largeur * hauteur;
    }
}