public class SoyMilk extends Decorator {
    Beverage beverage;
    SoyMilk(Beverage b){
        this.beverage = b;
    }

    @Override
    public int cost() {
        return beverage.cost()+2;
    }

}
