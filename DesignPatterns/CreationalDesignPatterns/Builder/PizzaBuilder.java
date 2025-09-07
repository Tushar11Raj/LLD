// Builder class
class PizzaBuilder {
    private String size;
    private boolean cheese;
    private boolean pepperoni;
    private boolean tomato;

    public PizzaBuilder(String size) {
        this.size = size;
    }

    public PizzaBuilder addCheese() {
        this.cheese = true;
        return this;
    }

    public PizzaBuilder addPepperoni() {
        this.pepperoni = true;
        return this;
    }

    public PizzaBuilder addTomato() {
        this.tomato = true;
        return this;
    }

    public Pizza build() {
        return new Pizza(size, cheese, pepperoni, tomato);
    }
}