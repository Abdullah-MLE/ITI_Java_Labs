//linear search

class Lab2{
	public static void main(String args[]){
	        int arr[]=new int[1000];
	        int min=arr[0],max=arr[0];
	        for(int i=0;i<1000;i++)arr[i]=i+1;
	        long start = System.nanoTime();
	        for(int i=0;i<1000;i++){
			if(arr[i]<min)min=arr[i];
			if(arr[i]>max)max=arr[i];	        
	        }
	        System.out.println(min);
	        System.out.println(max);
	        long end = System.nanoTime();
	        long total = end-start;
      	        System.out.println("Time of LinearSearch ms: " + total);
	}
}

/*
class Lab2{
	public static void main(String args[]){
	        int arr[]=new int[1000];
	        for(int i=0;i<1000;i++)arr[i]=i+1;
	        int min=arr[0],max=arr.length-1;
	        int target=1000;
	        long start = System.nanoTime();
	        while(min<=max){
	                int mid=min+(max-min)/2; 
	        	if(mid==target){
	        		System.out.println(mid);
	        		break;
	        	}
			else if(target<mid)max=mid-1;
			else min=mid+1;	        
	        }
	        long end = System.nanoTime();
	        long total = end-start;
      	        System.out.println("Time of BinarySearch in ms: " + total);//Time of BinarySearch in ms: 1355

	}
}*/
