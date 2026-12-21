


public class Lab1 {

 public void getMinAndMaxBruteForce(){
	 
	int arr[]=new int[1001];
	  for(int i=0;i<1001;i++){
		arr[i]=i;
	  }
	  
	long begin= System.nanoTime();
	 
	 int min=arr[0];
	int max=arr[0];

	for(int i=0;i<1001;i++){
	if(arr[i]<min){
	min=arr[i];
	}else if(arr[i]>max){
	max=arr[i];
	}
	}
	 long end= System.nanoTime();
	System.out.println("Minimum :" +min +" Maximum :"+max);
	System.out.println(end-begin + " ms");

 }
 
 public void getMInAndMaxBinarySearch(int target)
 {
	 	 
	int arr[]=new int[1001];
	  for(int i=0;i<1001;i++){
		arr[i]=i;
	  }
  
long timeBegin= System.nanoTime();
 //search for last element
	int start=0;
	int end=1000;
	int mid=(start+end)/2;
	int index=0;

	while(start<=end){
	 if(arr[mid]==target){
		index=mid;
	   break;
	 }else if(target<arr[mid]){
		 end=mid-1;
	 }else{
		 start=mid+1;
	 }
	mid=(start+end)/2;
	}
	 long timeEnd= System.nanoTime();
	 
	System.out.println("Target index :"+ index );
	System.out.println(timeEnd-timeBegin + " ms");

 } 
 
 
 public static void main(String args[])
{
	Lab1 l=new Lab1();
	System.out.println("Linearr search :");
  l.getMinAndMaxBruteForce();
  System.out.println("Binary search :");
    l.getMInAndMaxBinarySearch(0);
	 l.getMInAndMaxBinarySearch(500);
	  l.getMInAndMaxBinarySearch(999);
    l.getMInAndMaxBinarySearch(1000);

 

}

}