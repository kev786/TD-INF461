package builder.modifie;

public class MonteurPizzaVegetarienne extends MonteurPizza {
    public void monterPate() {
        pizza.setPate("intégrale");
    }

    public void monterSauce() {
        pizza.setSauce("tomate");
    }

    public void monterGarniture() {
        pizza.setGarniture("légumes grillés+olives");
    }
}
