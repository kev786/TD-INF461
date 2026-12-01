package builder.modifie;

public class Directeur {
    public Pizza construirePizzaPiquante() {
        MonteurPizza pizzap = new MonteurPizzaPiquante();
        return pizzap.getPizza();
    }

    public Pizza construirePizzaReine() {
        MonteurPizza pizzaReine = new MonteurPizzaReine();
        return pizzaReine.getPizza();
    }

    public Pizza construirePizzaVegetarienne() {
        MonteurPizza pizzaVegetarienne = new MonteurPizzaVegetarienne();
        return pizzaVegetarienne.getPizza();
    }
}
