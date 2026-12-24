package part1;
import java.util.*;
abstract class Shape{
    abstract void draw();
}
class Rectangle extends Shape{
    @Override
    void draw(){
        System.out.println("Drawing Rectangle");
    }
} 
class Circle extends Shape{
    @Override
    void draw(){
        System.out.println("Drawing Circle");
    }
} 
class Test{
    public static void drawShape(List<? extends Shape>lists){
        for(Shape s:lists){
            s.draw();
        }
    }
}



public class Lab1 {
    public static void main(String[] args) {
        ArrayList<Rectangle>rectangles=new ArrayList<>();
        ArrayList<Shape>shapes=new ArrayList<>();
        rectangles.add(new Rectangle());
        rectangles.add(new Rectangle());
        shapes.add(new Circle());
        shapes.add(new Rectangle());
        shapes.add(new Circle());
        Test.drawShape(shapes);
        Test.drawShape(rectangles);
    }
}
