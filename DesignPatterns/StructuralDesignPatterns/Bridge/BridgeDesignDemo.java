// Demonstration of Bridge Design Pattern using Shape and Color abstraction

// Abstraction
abstract class Shape {
    protected Color color;

    public Shape(Color color) {
        this.color = color;
    }

    public abstract void draw();
}

// Implementor
interface Color {
    void applyColor();
}

// Refined Abstraction
class Circle extends Shape {
    public Circle(Color color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.print("Circle filled with ");
        color.applyColor();
    }
}

// Refined Abstraction
class Square extends Shape {
    public Square(Color color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.print("Square filled with ");
        color.applyColor();
    }
}

// Concrete Implementor
class RedColor implements Color {
    public void applyColor() {
        System.out.println("red color.");
    }
}

// Concrete Implementor
class BlueColor implements Color {
    public void applyColor() {
        System.out.println("blue color.");
    }
}

public class BridgeDesignDemo {
    public static void main(String[] args) {
        Shape redCircle = new Circle(new RedColor());
        Shape blueSquare = new Square(new BlueColor());

        redCircle.draw();   // Output: Circle filled with red color.
        blueSquare.draw();  // Output: Square filled with blue color.
    }
}