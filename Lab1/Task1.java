import java.util.*;

public class Task1 {
	public static void findMinMax(int arr[]) {
		int min,max;
		min = max = arr[0];
		for (int i=0; i<arr.length; i++) {
			if (min > arr[i]) min = arr[i];
			if (max < arr[i]) max = arr[i];
		}
		System.out.println("min=" + min + " max=" + max);
	}
	
	public static void seqSearch(int arr[], int search) {
		for (int i=0; i<arr.length; i++) {
			if (search == arr[i]) {
				System.out.println("index=" + i);
				return;
			}
		}
		System.out.println("Can't Find it");
	}
	
	public static void binarySearch(int arr[], int search) {
		int start = 0;
		int end = arr.length - 1;
		while(start <= end) {
			int mid = start + ( end - start ) / 2;
			if (search == arr[mid]) {
				System.out.println("found it");
				return;
			} else if ( search < arr[mid] ) {
				end = mid-1;
			} else {
				start = mid+1;
			}
		}
		System.out.println("Can't Find it");
	}
	
	public static void main(String args[]) {
		int size = 1000;
		int arr[] = new int[size];
		for (int i=0; i<arr.length; i++) {
			arr[i] = i;
		}
		int search = arr[size-1];
		
		long start = System.currentTimeMillis();
		seqSearch(arr, search);
		long end = System.currentTimeMillis();
		long t = end-start;
		System.out.println("suqSearch=" + t);
		
		start = System.currentTimeMillis();
		findMinMax(arr);
		end = System.currentTimeMillis();
		t = end-start;
		System.out.println("findMinMax=" + t);
		
		start = System.currentTimeMillis();
		binarySearch(arr, search);
		end = System.currentTimeMillis();
		t = end-start;
		System.out.println("binarySearch=" + t);
		
		for (int i=0; i<arr.length; i++) {
			arr[i] = (int) (Math.random() * 1000);
		}
		
		Arrays.sort(arr);
		search = arr[size-1];
		start = System.currentTimeMillis();
		binarySearch(arr, search);
		end = System.currentTimeMillis();
		t = end-start;
		System.out.println("binarySearch2=" + t);
	}
}