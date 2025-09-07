import java.util.AbstractMap;
import java.util.Map;

public class FlyweightDemo {
    private static final String colors[] = {"Green", "Blue", "Red"};
    private static final Map<String, String> urlMap = Map.ofEntries(
        new AbstractMap.SimpleEntry<String, String>("Green", "url1"),
        new AbstractMap.SimpleEntry<String, String>("Blue", "url2"),
        new AbstractMap.SimpleEntry<String, String>("Red", "url3")
    );

    public static void main(String[] args) {
        for(int i=0;i<10;i++){
            String color = getColor();
            String url = urlMap.get(color);

            Ball ball = (Ball)BallFactory.getBall(color, url);

            ball.setCoordX(getX());
            ball.setCoordY(getY());
            ball.draw();
        }
    }

    private static String getColor(){
        return colors[(int)(Math.random()*colors.length)];
    }

    private static int getX(){
        return (int)(Math.random()*50);
    }

    private static int getY(){
        return (int)(Math.random()*50);
    }
}

/*
 * Here color and imgUrl is going to be only few and constant for most balls. so we can keep these qualities as constant and keep creating new objects using that.
 * 
 * 
 */