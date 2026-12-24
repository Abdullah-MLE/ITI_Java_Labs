class lesson2{
	
	public static void main(String args[]){
	if(args.length == 1){
		int arr[] = new int[1001];
		for(int i = 0; i < arr.length; i++){
			arr[i] = i;
		}
		int min = arr[0], max = arr[0];
		long startTime, endTime;
		
		// bubble sort
		startTime = System.nanoTime();
		for(int i = 0; i < arr.length; i++){
			for(int j = 1; j < arr.length - i - 1; j++){
				if(arr[j-1] > arr[j]){
					arr[j] += arr[j-1];
					arr[j-1] = arr[j] - arr[j-1];
					arr[j] -= arr[j-1];
				}
			}
		}
		endTime = System.nanoTime();
		System.out.println(endTime - startTime);
		
		// linear search
		if(args[0].equals("l")){
		startTime = System.nanoTime();
		for(int i = 1; i < arr.length; i++){
			min = (min > arr[i])? min : arr[i];
			max = (max < arr[i])? max : arr[i];
		}
		endTime = System.nanoTime();
		System.out.println(endTime - startTime);
		}
		// binary search
		else if(args[0].equals("b")){
		startTime = System.nanoTime();
		int target = 999;
		int loopCount = 0;
		int start = 0, end = arr.length - 1, mid = start + (int) (end - start)/2;
		while(start <= end){
		loopCount++;
			if(arr[mid] == target) break;
			else if( arr[mid] < target){
				end = mid - 1;
				mid = start + (int) (end - start)/2;
			}
			else{
				start = mid + 1;
				mid = start + (int) (end - start)/2;
			}
		}
		endTime = System.nanoTime();
		System.out.println(endTime - startTime);
		System.out.println(loopCount);
		}
	} else{
	System.out.println("enter l or b");
	}
	}
}



