
import java.util.*;

abstract class Shape {

    public abstract void draw();
}

class Rectangle extends Shape {

    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

class Circle extends Shape {

    @Override
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

public class Task1 {

    public static void drawShapes(List<? extends Shape> list) {
        for (Shape s : list) {
            s.draw();
        }
    }

    public static void main(String[] args) {
        ArrayList<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle());
        rectangles.add(new Rectangle());

        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Rectangle());
        shapes.add(new Circle());

        System.out.println("---Rectangles---");
        drawShapes(rectangles);

        System.out.println("---Shapes---");
        drawShapes(shapes);
    }
}
