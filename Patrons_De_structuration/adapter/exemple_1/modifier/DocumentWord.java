package Patrons_De_structuration.adapter.exemple_1.modifier;

public class DocumentWord implements Document {
    private final ComposantWord outilWord;

    public DocumentWord (ComposantWord outilWord){
        this.outilWord = outilWord;
    }

      @Override
    public int setContenu(String contenu) {
        return outilWord.wordDefinirTexte(contenu);
    }

    @Override
    public int dessine(){
        return outilWord.wordAfficherDocument();
    }

    @Override
    public  int imprime(){
        return outilWord.wordEnvoyerImprimante();
    }
}
