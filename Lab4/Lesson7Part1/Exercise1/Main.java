import java.util.ArrayList;
import java.util.List;

abstract class Shape {
    abstract void draw();
}

class Rectangle extends Shape {
    @Override
    void draw() {
        System.out.println("draw rectangle");
    }
}

class Circle  extends Shape{
    @Override
    void draw() {
        System.out.println("draw Circle");
    }
}

class Test {
    void drawAllShapes(ArrayList<? extends Shape> l){
        for(Shape c : l){
            c.draw();
        }
    }
}

class Main {
    public static void main(String args[]){
        ArrayList<Shape> l = new ArrayList<Shape>(List.of(
            new Circle(),
            new Rectangle(),
            new Circle(),
            new Circle(),
            new Rectangle(),
            new Rectangle()
        ));
        Test t = new Test();
        t.drawAllShapes(l);
    }
}
