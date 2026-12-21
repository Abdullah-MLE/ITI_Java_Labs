public class task2{
	static public void main(String[] args){
		int [] arr = {5, 10, 15, 20};
		int first = 0;
		int end = arr.length - 1;
		int target = 15;
		while (first <= end){
			int mid = (end+first)/2;
			if(arr[mid]== target){
				System.out.println(mid);
				return;
			}else if(arr[mid]>target){
				end = mid-1;
			}else if(arr[mid] < target){
				first = mid+1;
			}
				
		}
		
		int min = arr[0];
		int max = arr[0];
		long start = System.nanoTime();
		for(int i = 0; i< arr.length; i++){
			if(arr[i] > max){
				max = arr[i];
			}else if(arr[i]< min){
				min = arr[i];
			}
			
		}
		long end = System.nanoTime();
		System.out.println("Time: " + (end - start) + " ms");
		System.out.println(max);
		System.out.println(min);
		
	}


}
