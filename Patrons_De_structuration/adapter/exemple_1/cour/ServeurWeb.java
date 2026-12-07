package Patrons_De_structuration.adapter.exemple_1.cour;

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
    }
}
