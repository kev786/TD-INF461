package Patrons_De_structuration.adapter.exemple_1.modifier;

public class DocumentPdf implements Document  {
    private final ComposantPdf outilPdf ;

    public DocumentPdf(ComposantPdf outilPdf) {
        this.outilPdf = outilPdf;
    }

    @Override
    public int setContenu(String contenu) {
        return outilPdf.pdfFixeContenu(contenu);
    }

    @Override
    public int dessine(){
        return outilPdf.pdfPrepareAffichage() + outilPdf.pdfRafraichir() + outilPdf.pdfTermineAffichage();
    }

    @Override
    public  int imprime(){
        return outilPdf.pdfEnvoieImprimante();
    }

}
