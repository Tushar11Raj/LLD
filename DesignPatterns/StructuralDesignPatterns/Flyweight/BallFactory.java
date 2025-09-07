import java.util.HashMap;

public class BallFactory {
    private static final HashMap<String, Ball> ballMap = new HashMap<>();
    public static Ball getBall(String color, String url){
        String ballKey = color+url;

        Ball ball = (Ball) ballMap.get(ballKey);

        if(ball == null){
            ball = new Ball(color, url);
            ballMap.put(ballKey, ball);
            System.out.println("Created ball object for color: "+color);
        }

        return ball;
    }
}
