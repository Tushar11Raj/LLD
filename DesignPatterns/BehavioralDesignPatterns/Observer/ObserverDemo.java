import java.util.List;
import java.util.Arrays;

public class ObserverDemo {
    public static void main(String[] args) {
        List<Subscriber> subs = Arrays.asList(
            new Subscriber("Naman"),
            new Subscriber("Croma"),
            new Subscriber("Ram"),
            new Subscriber("Sita"),
            new Subscriber("Neo")
        );

        Subject telusko = new Channel();

        for(Subscriber sub : subs){
            telusko.subscribe(sub);
            sub.subscribeChanel(telusko);
        }

        telusko.upload("Javatutorial");


        
    }
}
