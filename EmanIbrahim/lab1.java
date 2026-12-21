import java.util.Random;

class Search {
	Search() {}
	public boolean binarySearch(int[] arr, int size, int target) {
		int min = 0; 
		int max = size - 1;
		
		while (min <= max) {
			int mid = min + (max - min) / 2;
			if (arr[mid] == target) {
				return true; 
			}
			else if (arr[mid] > target) {
				max = mid - 1; 
			}
			else {
				min = mid + 1;
			}
		}
		return false;
	}
	
	public boolean linearSearch(int[] arr, int size, int target) {
		for (int i = 0; i < size; i++) {
			if (arr[i] == target) {
				return true;
			}
		} 
		return false;
	}
}


class lab1 {
	public static void main (String args[]) {
		if (args.length < 2 || args.length > 2) {
			System.out.println("javac <number> <string>");
			return; 
		}
		
	
		System.out.println("Hello: " + args[1]);
		int lineCount = Integer.parseInt(args[0]);
		for (int i = 0; i < lineCount; i++) {
			System.out.println(args[1]);
		}
		
		// array search
		
		int arraySize = 1000;
		int numberArray[] = new int[arraySize];
		
		for (int i = 0; i < arraySize; i++) {
			numberArray[i] = i;
		} 
		
		Search searchObj = new Search(); 
	// binary 1
		long startTime = System.nanoTime ();
		boolean result1 = searchObj.binarySearch(numberArray, arraySize, 999);
		long endTime = System.nanoTime ();
				
		long duration1 = endTime - startTime;
		System.out.println(result1 + "  " + duration1);
	// linear 1
		long startTime2 = System.nanoTime ();
		boolean result2 = searchObj.linearSearch(numberArray, arraySize, 999);
		long endTime2 = System.nanoTime ();
		
		long duration2 = endTime2 - startTime2;
		System.out.println(result2 + "  " + duration2);		
	}
}


