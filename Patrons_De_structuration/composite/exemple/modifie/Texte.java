package modifie;
public abstract class Texte {

    private final String titre;
    private final String preambule;

    protected Texte(String titre, String preambule) {
        this.titre = titre;
        this.preambule = preambule;
    }

    public abstract int longueur();

    public void ajout(Texte txt) {
        throw new UnsupportedOperationException(
            "Cet élément ne peut pas contenir d'autres textes"
        );
    }

    public void retrait(int index) {
        throw new UnsupportedOperationException(
            "Cet élément ne peut pas retirer de sous-éléments"
        );
    }
}
