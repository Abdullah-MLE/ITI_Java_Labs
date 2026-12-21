import java.util.Random;
public class Task2{

public static void main(String args[]){
int arr[]=new int[1000];
Random r = new Random();
for(int i =0;i<1000;i++){
arr[i]=i;
}
boolean flag =false;
int target=arg[0];
 long start = System.nanoTime();
 int min=0,max=999;
 int mid;
while(min<=max){

mid=min+((max-min)/2);
if(arr[mid]==target){
	flag= true;
break;
}else if(target<arr[mid]){
max=mid-1;
}else{
min=mid+1;

}
     	  
}
long end = System.nanoTime();
    System.out.println( end-start );
	 System.out.println(flag);
}

}