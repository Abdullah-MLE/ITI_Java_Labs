public class day1lab2{
        static void GetMinAndMax(int arr[]){
                int min=arr[0];
                int max=0;
                for(int i = 0 ; i < arr.length ; i ++ ){
                        if(arr[i]<min){
                                min=arr[i];
                        }
                        if(arr[i]>max){
                                max=arr[i];
                        }
                }
		System.out.print(min);
		System.out.print(max);
		
        }
	static int  BinarySearch(int arr[], int key){
		int left =0;
		int right =  arr.length-1;
		int mid = (left+right)/2;
		while(left<=right){
			mid = (left+right)/2;
			if(key == arr[mid]){
				return mid;
			}
			else if (key<arr[mid]){
				right=mid-1;

			}
			else {
				left = mid+1;
			}


		}
		return -1;
	}



	public static void main(String args[]){
		int[] numbers = new int[1000];
		for(int i = 0 ; i < numbers.length ; i ++){
			numbers[i] = i;
		}
		long StartTime = System.nanoTime();
		GetMinAndMax(numbers);
		long EndTime = System.nanoTime();
		long time =EndTime-StartTime;
		System.out.println(time);
		System.out.println(" ");
		long StartTime2 = System.nanoTime();
		BinarySearch(numbers,999);
		long EndTime2 = System.nanoTime();
		long time2 =EndTime2-StartTime2;
		System.out.println(time2);
	}

};

