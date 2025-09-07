public class BuilderDesignPattern {
    public static void main(String[] args) {
        Pizza pizza = new PizzaBuilder("Large")
                .addCheese()
                .addPepperoni()
                .build();

        System.out.println(pizza);
    }
}