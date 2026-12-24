package Exercise1;

import java.util.ArrayList;

public class Test
{
    public static void drawShape(ArrayList<? extends Shape> shapes)
    {
        for(Shape s:shapes)
            s.draw();
    }
}
