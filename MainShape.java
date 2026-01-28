// Abstract class
abstract class Shape {
    abstract double area();
}

// Interface
interface Drawable {
    void draw();
}

// Circle class
class Circle extends Shape implements Drawable {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

// Rectangle class
class Rectangle extends Shape implements Drawable {
    private double length, width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

   
    double area() {
        return length * width;
    }

   
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

public class MainShape {
    public static void main(String[] args) {
        Shape c = new Circle(5);
        Shape r = new Rectangle(4, 6);

        Drawable d1 = (Drawable) c;
        Drawable d2 = (Drawable) r;

        System.out.println("Circle Area: " + c.area());
        d1.draw();

        System.out.println("Rectangle Area: " + r.area());
        d2.draw();
    }
}
