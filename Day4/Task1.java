import java.util.ArrayList;

abstract class Shape {
  String name;

  Shape(String name) {
    this.name = name;
  }

  public abstract void draw();
}

class Circle extends Shape {
  Circle() {
    super("Circle");
  }

  @Override
  public void draw() {
    System.out.println("Drawing a " + name);
  }
}

class Rectangle extends Shape {
  Rectangle() {
    super("Rectangle");
  }

  @Override
  public void draw() {
    System.out.println("Drawing a " + name);
  }
}

class Test {
  public static void  draw(ArrayList<? extends Shape> shapes) {
    for (Shape s : shapes) {
      s.draw();
    }
  }
}

public class Task1 {
  public static void main(String[] args) {
    ArrayList<Shape> shapes = new ArrayList<>();
    ArrayList<Rectangle> rects = new ArrayList<>();
    shapes.add(new Circle());
    shapes.add(new Rectangle());
    shapes.add(new Circle());
    shapes.add(new Rectangle());

    rects.add(new Rectangle());
    rects.add(new Rectangle());
    rects.add(new Rectangle());

    Test.draw(shapes);
    System.out.println("**************************************************************");
    Test.draw(rects);

  }
}