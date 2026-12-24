import java.util.ArrayList;
abstract class Shape{
    public abstract void draw();
}
class Rectangle extends Shape{
    @Override
    public void draw() {
        System.out.println("I am a Rectangle");        
    }
}
class Circle extends Shape{
    @Override
    public void draw() {
        System.out.println("I am a Circle");        
    }
}

class Ex1{
    public static void drawShapes(ArrayList<? extends Shape> lists){
        for(Shape s:lists){
            s.draw();
        }
    }
    public static void main(String args[]){
        ArrayList<Rectangle> recs=new ArrayList<Rectangle>();
        recs.add(new Rectangle());
        recs.add(new Rectangle());
        recs.add(new Rectangle());
        ArrayList<Shape> circs=new ArrayList<Shape>();
        circs.add(new Circle());
        circs.add(new Circle());
        circs.add(new Circle());
        drawShapes(circs);
        drawShapes(recs);
    }
    
}