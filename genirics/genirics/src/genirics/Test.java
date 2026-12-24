package genirics;

import java.util.*;

public class Test {
	public void   test(List <? extends Shape> list){
		for(Shape s : list ) s.draw();
	}
}
