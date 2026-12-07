package Patrons_De_structuration.adapter.exemple_1.modifier;

public class DocumentHtml implements Document {

    @Override
    public int setContenu (String contenu) {
        System.out.println("DocumentHtml.setContenu() : " + contenu);
        return 0;
    }

    @Override
    public int dessine() {
        System.out.println("DocumentHtml.desine()");
        return 0;
    }

    @Override
    public int imprime(){
        System.out.println("DocumenentHtlm.imprime()");
        return 0;
    }
}
