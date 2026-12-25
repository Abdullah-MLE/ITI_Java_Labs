public class Rectangle extends Shape {
    private int side;

    Rectangle(int side) {
        this.side = side;
    }

    public void draw() {
        System.out.println("The Rectangle have side equal " + side);
    }
}
