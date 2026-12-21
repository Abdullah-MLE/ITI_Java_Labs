import java.util.function.Function;
public class Task1 {
public static void main(String args[]){
Function <Double, Double> tof = new Function <Double, Double>(){
	@Override
        public Double apply(Double c) {
		 return c*9/5+32;
		}

};
Function <Double[], Double[]> getQuad = new Function <Double[], Double[]>(){

	@Override
 public Double[] apply(Double [] in) {
		if(in.length!=3){
		System.out.println("wrong input");
		return null;
		}

double a= in[0];
double b= in[1];
double c= in[2];
if (a == 0) {
    System.out.println("Not a quadratic equation");
    return null;
}
double delta = b*b - 4*a*c;
	if(delta >=0){
	  double x1 = (-b + Math.sqrt(delta)) / (2*a);
    double x2 = (-b - Math.sqrt(delta)) / (2*a);
	return new Double[]{x1,x2};
}else{	
	    System.out.println("Complex roots");	
		 return null;
		}
 }
};
 Double result=tof.apply(5.0);
 Double[] quadResult =getQuad.apply(new Double[]{2.0, -5.0, 2.0});
  System.out.println("result of to fahrenhite task celius =5 result= "+result);
  if(quadResult != null){
    System.out.println("result of Quad Task x1= "+quadResult[0]+" , x2="+quadResult[1]);

  }

}
}
