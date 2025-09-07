public class AdapterDesignPattern {
    public static void main(String[] args) {
        // Using Adapter Pattern: PenAdapter allows FountainPen to be used as a Pen
        Pen pen = new PenAdapter(new FountainPen());
        pen.write("Hello, Adapter Pattern!");
    }
}

// Target interface
interface Pen {
    void write(String text);
}

// Adaptee class
class FountainPen {
    public void write(String text) {
        System.out.println("FountainPen writes: " + text);
    }
}

// Adapter class
class PenAdapter implements Pen {
    private FountainPen fountainPen;

    public PenAdapter(FountainPen fountainPen) {
        this.fountainPen = fountainPen;
    }

    @Override
    public void write(String text) {
        fountainPen.write(text);
    }
}