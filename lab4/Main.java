import java.util.ArrayList;
public class Main {
    public static void main(String args[]){
        //Qusetion1
        ArrayList <Rectangle> r = new ArrayList<>();
        r.add(new Rectangle());
        r.add(new Rectangle());

        ArrayList <Shape> s = new ArrayList<>();
        s.add(new Rectangle());
        s.add(new Circle());

        Test.drawShape(s);
        Test.drawShape(r);

        System.out.println("===================");
        //Question2
        Complex<Integer> c1 = new Complex<>(3, 2);
        Complex<Integer> c2 = new Complex<>(5, 4);

        Complex<Double> resultadd = c1.add(c2);
        Complex<Double> resultsub = c1.sub(c2);
        Complex<Double> resultmult = c1.mult(c2);


        System.out.println("Addition :"+resultadd.getReal() + " + " 
                           + resultadd.getImg() + "i");
        System.out.println("Subtraction :"+resultsub.getReal() + " + " 
                            + resultsub.getImg() + "i");
        System.out.println("multiplication :"+resultmult.getReal() + " + " 
                            + resultmult.getImg() + "i");

        //Qusetion3
        System.out.println("===================");
        String s1 = "Hello";
        String s2 ="Javaaaaaaa";
        String Longer = StringUtils.betterString(s1,s2,
            (a, b) -> a.length() > b.length()
        );
        String first = StringUtils.betterString(s1,s2,
            (a, b) -> true
        );
        System.out.println("Longer: "+Longer);
        System.out.println("First: "+first);

        //Qusetion4
        System.out.println("===================");
        boolean checkstr = StringUtils.isAlphabet("Hellooo");
        boolean checkstr2 = StringUtils.isAlphabet("Hiiii5555");
        System.out.println(checkstr);
        System.out.println(checkstr2);



    }
}  

