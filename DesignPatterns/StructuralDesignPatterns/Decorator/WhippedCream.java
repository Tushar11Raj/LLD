public class WhippedCream extends Decorator {
    Beverage beverage;
    WhippedCream(Beverage b){
        this.beverage = b;
    }

    @Override
    public int cost() {
        return beverage.cost()+2;
    }

}