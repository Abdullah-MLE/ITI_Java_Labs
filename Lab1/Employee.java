

class Employee{

 static int findMin(int [] arr){
    int min = arr[0];
    for(int i=0; i<arr.length; i++){
      if(arr[i] < min){
        min = arr[i];
      }
    }
    return min;
  }
  
   static   int findMax( int [] arr){
    int max = arr[0];
    for(int i=0; i<arr.length; i++){
      if(arr[i] > max){
        max = arr[i];
      }
    }
    return max;
  }
  
  
  static int binarySearch(int arr[], int target){
    int low = 0;
    int high = arr.length-1;
    //int mid = (low + high) / 2;
    
    while(low <= high)
    {
      mid = (low + high) / 2;
      if (target == arr[mid] )
        return mid;
      else if(target > arr[mid]){
      
            low = mid + 1;
      }
      else {
            high = mid -1;
      }
    }
  return -1;
  }

public static void main(String args[]){

     
  System.out.println("Hello");
  int [] arr  = new int [1000000000];
  for(int i=0; i< arr.length ; i++){
    arr[i] = i;
  }
  long startBruteTime = System.currentTimeMillis();
  System.out.println(findMax(arr));
  long endBruteTime = System.currentTimeMillis();
  long bruteCostTime = endBruteTime - startBruteTime;
  System.out.println("Brute time: "+bruteCostTime+ "ms");
  
  
  long startBinaryTime = System.currentTimeMillis();
  System.out.println(binarySearch(arr, 999999999));
  long endBinaryTime = System.currentTimeMillis();
  long binaryCostTime = endBinaryTime - startBinaryTime;
  System.out.println("Binary time: "+binaryCostTime+ "ms");
  
  

  

  



}


}
