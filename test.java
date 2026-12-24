import java.util.ArrayList;

abstract class Shape{

    abstract void draw();
}

class Rectangle extends Shape{
    @Override
    void draw() {
        System.out.println("rectangle");
        
    }
}

class Circle extends Shape{
    @Override
    void draw() {
        System.out.println("circle");
    }
}

public class test{
    static void DrawAll( ArrayList<? extends Shape> shapes){
        for(Shape shape : shapes){
            shape.draw();
        }
    }
    public static void main(String [] args){
        Rectangle r1=new Rectangle();
        Circle c1=new Circle();
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Rectangle());
        shapes.add(new Circle());
        shapes.add(new Rectangle());
        shapes.add(new Circle());
        DrawAll(shapes);
    }
}