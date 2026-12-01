public class Directeur {

    //contruire pizza reine (Note: le commentaire est inversé dans l'image originale)
    public Pizza construirePizzaPiquante() {
        MonteurPizza pizzap = new MonteurPizzaPiquante();

        return pizzap.getPizza();
    }

    //contruire pizza Piquante (Note: le commentaire est inversé dans l'image originale)
    public Pizza construirePizzaReine() {
        MonteurPizza pizzaReine = new MonteurPizzaReine();

        return pizzaReine.getPizza();
    }

    public Pizza construirePizzaSimple() {
        MonteurPizza pizzaSimple = new MonteurPizzaSimple();

        return pizzaSimple.getPizza();
    }
}