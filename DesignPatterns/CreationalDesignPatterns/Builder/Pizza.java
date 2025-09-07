// Product class
class Pizza {
    private String size;
    private boolean cheese;
    private boolean pepperoni;
    private boolean tomato;

    public Pizza(String size, boolean cheese, boolean pepperoni, boolean tomato) {
        this.size = size;
        this.cheese = cheese;
        this.pepperoni = pepperoni;
        this.tomato = tomato;
    }

    @Override
    public String toString() {
        return "Pizza [size=" + size +
                ", cheese=" + cheese +
                ", pepperoni=" + pepperoni +
                ", tomato=" + tomato + "]";
    }
}