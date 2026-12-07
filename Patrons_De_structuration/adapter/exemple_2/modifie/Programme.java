package Patrons_De_structuration.adapter.exemple_2.modifie;

public class Programme {
    public static void main(String[] args) {

        //calculer l'aire et le périmètre d'un carré
        Icarre carre = new Carre(10);
        System.out.println("Aire du carré : " + carre.aire());
        System.out.println("Périmètre du carré : " + carre.perimetre());

        //calculer l'aire et le périmètre d'un rectangle en utilisant l'adaptateur
        Rectangle rectangle = new Rectangle(12, 2);
        Icarre adaptRectangle = new AdaptRectangle(rectangle);
        System.out.println("Aire du rectangle : " + adaptRectangle.aire());
        System.out.println("Périmètre du rectangle : " + adaptRectangle.perimetre());

        //calculer l'aire et le perimetre du trapeze
        Trapeze trapeze = new Trapeze(10, 6, 4, 5, 5);
        Icarre adaptTrapeze = new AdaptTrapeze(trapeze);
        System.out.println("Aire du trapeze : " + adaptTrapeze.aire());
        System.out.println("Périmètre du trapeze : " + adaptTrapeze.perimetre());
    }
}
