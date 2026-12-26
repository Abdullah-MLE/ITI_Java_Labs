import java.util.ArrayList;

class Test {
    void drawAllShapes(ArrayList<? extends Shape> l){
        for(Shape c : l){
            c.draw();
        }
    }
}