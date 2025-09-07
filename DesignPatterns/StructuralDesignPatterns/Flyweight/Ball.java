public class Ball {
    private int id;
    private String color;
    private String imgUrl;

    private int coordX;
    private int coordY;

    

    public Ball(String color, String imgUrl) {
        id = (int)(Math.random()*500);
        this.color = color;
        this.imgUrl = imgUrl;
    }
    public int getCoordX() {
        return coordX;
    }
    public void setCoordX(int coordX) {
        this.coordX = coordX;
    }
    public int getCoordY() {
        return coordY;
    }
    public void setCoordY(int coordY) {
        this.coordY = coordY;
    }

    public void draw(){
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Ball [id=" + id + ", color=" + color + ", imgUrl=" + imgUrl + ", coordX=" + coordX + ", coordY="
                + coordY + "]";
    }

    
    
    

}
