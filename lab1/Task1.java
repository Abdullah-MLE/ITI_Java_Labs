import java.util.Random;
public class Task1{
public static void main(String args[]){
int arr[]=new int[1000];
Random r = new Random();
for(int i =0;i<1000;i++){
arr[i]=r.nextInt(1000);
}
int min=arr[0];
int max= arr[0];
 long start = System.nanoTime();
for(int i =0;i<1000;i++){
if(arr[i]<min){
min=arr[i];
}
if(arr[i]>max){
max=arr[i];
}
}
    long end = System.nanoTime();
    System.out.println( end-start );
	 System.out.println(max);
	  System.out.println(min);

}
}