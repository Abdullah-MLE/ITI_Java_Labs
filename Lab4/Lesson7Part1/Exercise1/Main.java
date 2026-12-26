import java.util.ArrayList;
import java.util.List;

// upper bound, lower bound, unbounded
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
