package builder.modifie;

public class Client {
    public static void main(String[] args) {
        Directeur directeur = new Directeur();

        System.out.println("........................Pizza Reine Fabriquée........................");
        directeur.construirePizzaReine().print();

        System.out.println("........................Pizza Piquante Fabriquée........................");
        directeur.construirePizzaPiquante().print();

        System.out.println("........................Pizza Végétarienne Fabriquée........................");
        directeur.construirePizzaVegetarienne().print();
    }
}
