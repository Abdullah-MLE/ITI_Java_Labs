import java.util.ArrayList;

// Question 1
abstract class Shape {
    public abstract void draw();

}

class Rectangle extends Shape {
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

class Circle extends Shape {
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Test {
    public static void Testing(ArrayList<? extends Shape> s) {
        for (Shape shape : s) {
            shape.draw();
        }
    }
}