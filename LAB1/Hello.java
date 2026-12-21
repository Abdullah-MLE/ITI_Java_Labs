public class Hello {
	
	public static void main(String args[]){

		

		
		
		
		int arr[] = new int[1000];  
		for(int i = 0; i<arr.length;i++){
			arr[i] = i;
		}
		int minNum = min(arr);
		
		long maxTime = System.nanoTime();
		int maxNum = max(arr);
        long maxEndTime =System.nanoTime();
        long maxDuration = maxEndTime - maxTime;
	
		
		long binaryTime = System.nanoTime();
		int num = binarySearch(arr , 999);
        long binaryEndTime =System.nanoTime();
        long durationBinary = binaryEndTime - binaryTime;
	    System.out.println("Element found at " + num);
	    System.out.println("BinarySearch Time " + durationBinary);
			System.out.println("Max Time " + maxDuration);

   
	    System.out.println("MIN " + minNum);
		System.out.println("MAX " + maxNum);
		

	}
	
	public static int  min(int arr[]){
		int minValue = arr[0];
		for(int i=0;i<arr.length;i++){
			if(arr[i+1] < minValue){
				minValue = arr[i+1];
			}
			i++;
		}
		return minValue;
	}
	
		public static int  max(int arr[]){
		int maxValue = arr[0];
		for(int i=0;i<arr.length;i++){
			if(arr[i+1]  > maxValue){
				maxValue = arr[i+1]; 
			}
			i++;
		}
		return maxValue;
	}

	 	public static int binarySearch(int[] arr, int key) {
    int left = 0;
    int right = arr.length - 1;

    while (left <= right) {
        int mid = left + (right - left) / 2;

        if (arr[mid] == key) {
            return mid;            
        } else if (key < arr[mid]) {
            right = mid - 1;       
        } else {
            left = mid + 1;        
        }
    }

    return -1;                    
}

	
}