package Patrons_De_structuration.bridge.modifier;

public class Client {

    public static void main(String[] args){

        Forme rectangleRouge = new Rectagle(new Rouge());
        Forme rectangleBleu = new Rectagle(new Bleu());
        Forme rectangleVert = new Rectagle(new Vert());

        Forme cercleRouge = new Cercle(new Rouge());
        Forme cercleBleu = new Cercle(new Bleu());
        Forme cercleVert = new Cercle(new Vert());

        Forme triangleVert = new Triangle(new Vert());
        Forme triangleBleu = new Triangle(new Bleu());
        Forme triangleRouge = new Triangle(new Rouge());

        rectangleRouge.colorier();
        rectangleBleu.colorier();
        rectangleVert.colorier();

        cercleRouge.colorier();
        cercleBleu.colorier();
        cercleVert.colorier();

        triangleVert.colorier();
        triangleBleu.colorier();
        triangleRouge.colorier();
    }
}
