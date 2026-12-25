public class Circle extends Shape {
    private int radius;

    Circle(int radius) {
        this.radius = radius;
    }

    public void draw() {
        System.out.println("The Circle have radius equal " + radius);
    }
}
