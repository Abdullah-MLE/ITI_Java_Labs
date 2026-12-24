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