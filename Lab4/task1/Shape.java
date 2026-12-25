
import java.util.ArrayList;
import java.util.List;


abstract class Shape {
abstract  void draw();

}

class Rectangle extends Shape {

@Override
void draw()
{
System.out.println("Iam Shpae");
}

}

class Circle extends Shape

{

@Override
void draw()
{
System.out.println("Iam Circle");
}

}

class Test {

    public void draw(List<? extends Shape> lists) {

        for (Shape s : lists) {

            s.draw();
        }
    }

}

class Main {

    public static void main(String[] args)

    {
        ArrayList<Rectangle> MyRectangle = new ArrayList<>();
        Rectangle R1 = new Rectangle();
        Shape C1 = new Circle();
        Rectangle R3 = new Rectangle();

        MyRectangle.add(R1);
        MyRectangle.add(R3);


        ArrayList<Shape> MyShape = new ArrayList<>();
        
        MyShape.add(R1);
        MyShape.add(C1);
        MyShape.add(R3);
        
        
        Test t=new Test();
        t.draw(MyRectangle);
        System.out.println("======================");

        t.draw(MyShape);

    }

}