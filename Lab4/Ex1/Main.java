import java.util.ArrayList;
import java.util.List;

abstract class Shape {
  abstract void draw();
}

class Rectangle extends Shape {
  @Override
  void draw() {
    System.out.println("drawing rectangle..");
  }
};
class Circle extends Shape {
  @Override
  void draw() {
    System.out.println("drawing circle..");
  }
};

public class Main {
  public static void drawShapes(List<? extends Shape> lists) {
    for (Shape s : lists) {
      s.draw();
    }
  }

  public static void main(String args[]) {
    ArrayList<Rectangle> rectanglesList = new ArrayList<>();
    ArrayList<Shape> Shape = new ArrayList<>();
    rectanglesList.add(new Rectangle());
    rectanglesList.add(new Rectangle());

    Shape.add(new Rectangle());
    Shape.add(new Circle());

    Main.drawShapes(rectanglesList);
    Main.drawShapes(Shape);
  }
}

// ### Additional Task: Search about Why can a Shape hold its subclasses but List<Shape> cannot?
/*
The reason Shape accepts subclasses is basic polymorphism: a Circle is a Shape. We are talking about
a single object. However, List<Shape> rejects List<Circle> because Java generics are invariant—we
are talking about a container. A list of circles is not the same thing as a list of shapes. If Java
allowed it, you could use the List<Shape> reference to add a Square into what is actually a
List<Circle>, which would break type safety. So, Java blocks it at compile time.
 */
