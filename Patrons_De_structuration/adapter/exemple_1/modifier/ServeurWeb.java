package Patrons_De_structuration.adapter.exemple_1.modifier;

public class ServeurWeb {
    public static void main(String[] args) {
        Document docHtml = new DocumentHtml();
        docHtml.setContenu("Contenu du document HTML");
        docHtml.dessine();
        docHtml.imprime();

        ComposantPdf outilPdf = new ComposantPdf();
        Document docPdf = new DocumentPdf(outilPdf);
        docPdf.setContenu("Contenu du document PDF");
        docPdf.dessine();
        docPdf.imprime();

        ComposantWord outilWord = new ComposantWord();
        Document docWord = new DocumentWord(outilWord);
        docWord.setContenu("Contenu du document Word");
        docWord.dessine();
        docWord.imprime();
    }
}
