
import  java.util.function.Function;
public class Temperature{

public double [] getQuadratic(double a,double b,double c){
	double upperPart=Math.pow(b,2)-(4*a*c);
	if(upperPart<0 || a==0){
	return new double []{0,0};
	}
double result1=(-b+Math.sqrt(upperPart))/(2*a);
double result2=(-b-Math.sqrt(upperPart))/(2*a);

	return new double []{result1,result2};
}

public static void main(String args[]){
Function <Double,Double> getFeherin=new Function <Double,Double> (){
@Override
 public Double apply(Double temperature){
	 return (temperature*1.8)+32;
	 
 }

};
double fehTemp=getFeherin.apply(5.0);
System.out.println(fehTemp);


Temperature t=new Temperature();
double [] quadraticResults=t.getQuadratic(1.0,5.0,6.0);
int index =1;
for(double result:quadraticResults){
	
	System.out.println("x"+index+" : "+result);
	index++;
}

}}