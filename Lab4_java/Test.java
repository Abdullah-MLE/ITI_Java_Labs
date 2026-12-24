import java.util.ArrayList;
import java.util.function.BiFunction;
public class Test {
    public static void drawShapes(ArrayList<Shape> shapes){
      for(Shape shape : shapes){
       shape.draw();
      }
    }
    public static String betterString(String s1, String s2, BetterString better){
        String res= better.whichisbetter(s1,s2)?s1:s2;
        return res;
    }
    public static boolean isLetter(String s1){
        for(int i=0;i<s1.length();i++){
         if(Character.isDigit(s1.charAt(i)))
            return false;
        }
        return true;
    }
    public static void main(String []args){
     ArrayList<Shape> shapes=new ArrayList<>();
     Rectangle rec=new Rectangle();
     Rectangle rec2=new Rectangle();
     Circle c1=new Circle();
     shapes.add( rec);
     shapes.add( rec2);
     shapes.add( c1);
     drawShapes( shapes);
     Complex<Integer> com1=new Complex<Integer>(10, 13);
     Complex<Integer> com2=new Complex<Integer>(11, 12);
     Complex<Integer> comres=com1.addition_Subtraction((a,b)->a+b,com2);
     System.out.println(comres.img);
     System.out.println(comres.real);
     System.out.println(betterString("shahd","ahmedmohamed",(s1,s2)->s1.length()>s2.length()));
     System.out.println(betterString("shahd","ahmedmohamed",(s1,s2)->true));
     System.out.println( isLetter("shahd137"));
     System.out.println( isLetter("shahd"));
    }
}
