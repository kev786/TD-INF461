package modifie;


public class Paragraphe extends Texte {

    private final String contenu;

    public Paragraphe(String titre, String preambule, String contenu) {
        super(titre, preambule);
        this.contenu = contenu;
    }

    @Override
    public int longueur() {
        return contenu.length();
    }
}
