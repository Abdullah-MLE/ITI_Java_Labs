package shapes;

import java.util.List;

public class Canvas {
    public void printPic(List<? extends Shape> shapes) {
        for (Shape s : shapes) {
            s.draw();
        }
    }
}
