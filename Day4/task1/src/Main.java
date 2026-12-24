import java.util.List;
import java.util.ArrayList;

abstract class Shape
{
    abstract public void Draw();
}


class Test {
    public void drawPics (List < ? extends Shape > lists){
        for (Shape s : lists) {

            s.Draw();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        Circle c = new Circle();
        Test t = new Test();
        ArrayList<Shape> arr = new ArrayList<>();
        arr.add(r);
        arr.add(c);

        t.drawPics(arr);

    }
}