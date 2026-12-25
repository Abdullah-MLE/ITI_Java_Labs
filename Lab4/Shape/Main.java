import java.util.ArrayList;

abstract class Shape{
    public abstract void draw();
}


class Rectangle extends Shape {
    public void draw(){
        System.out.println("Wooow Rectangle");
    }
}

class Circle extends Shape {
    public void draw(){
        System.out.println("Wooow Circle");
    }


}

class Main {
    public static void draws(ArrayList <? extends Shape> list){
        for(Shape s : list){
            s.draw();
        }
    }
    public static void main (String [] args){
        ArrayList<Shape> shapes = new ArrayList<Shape>();
        ArrayList <Rectangle> rectangles = new ArrayList <Rectangle>();

        shapes.add(new Circle());
        shapes.add(new Rectangle());

        rectangles.add(new Rectangle());
        draws(shapes); 
        draws(rectangles); 
    }
}
