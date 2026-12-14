package Patrons_De_structuration.bridge.cour;

public class Client {

    public static void main(String[] args){

        Forme rectangleRouge = new Rectagle(new Rouge());
        Forme rectangleBleu = new Rectagle(new Bleu());

        Forme cercleRouge = new Cercle(new Rouge());
        Forme cercleBleu = new Cercle(new Bleu());

        rectangleRouge.colorier();
        rectangleBleu.colorier();

        cercleRouge.colorier();
        cercleBleu.colorier();
    }
}
