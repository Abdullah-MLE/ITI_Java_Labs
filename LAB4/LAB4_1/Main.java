import java.util.ArrayList;
import java.util.List;
abstract class Shape {
    abstract void draw();
}
class Rectangle extends Shape {
    void draw(){
        System.out.println("Drawing a rectangle");
    }
}
class Circle extends Shape {
    void draw(){
        System.out.println("Drawing a circle");
    }
}

class Main {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Rectangle());
        shapes.add(new Circle());
        drawAll(shapes);
    }

    public static void drawAll(List<? extends Shape> shapes){
        for (Shape shape : shapes){
            shape.draw();
            }
    }
}