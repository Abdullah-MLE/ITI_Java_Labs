
public class Lab1
{
	public static void main(String args[])
	{
		System.out.println("Hello ");
		int num = Integer.parseInt(args[0]);
		String str = args[1];

		for(int i = 0;i<num;i++)
		{
			System.out.println("");
		}

		System.out.println(str);
		
		System.out.println("----------------------------------------------");
		
		Search e = new Search();
		e.FillArray();
		//e.PrintArray();
		//e.linearSearchMin();
		//e.linearSearchMax();
		
		e.linearSearch(999);
		e.BinarySearch(999);
		
		
		
		
		

	}
	
}

class Search
{
	int arr[];
	Search()
	{}
	void FillArray()
	{
		arr = new int[1001];
		for(int i = 1;i<=arr.length;i++)
			arr[i-1] = i;
	}
	
	
	
	void PrintArray()
	{
		for(int i = 0;i<arr.length;i++)
			System.out.println(arr[i]);
	}
	
	void linearSearchMin()
	{
		long start = System.nanoTime();
		
		int min = arr[0];	
		
		for(int i = 0;i<arr.length;i++)
		{
			if(min > arr[i])
				min = arr[i];
						
		}
		
		long end = System.nanoTime();
		
		long time = end - start;
		
		System.out.println("Time of min linear search " + time);
		
		System.out.println("min = " + min);
		
	}
	
	void linearSearchMax()
	{
		long start = System.nanoTime();

		int max = arr[0];
		
		for(int i = 0;i<arr.length;i++)
		{
			
			if(max < arr[i])
				max = arr[i];	
		}
		
		long end = System.nanoTime();
		
		long time = end - start;

		System.out.println("Time of max linear search " + time);
		
		System.out.println(" max = " + max);
		
	}
	
	void linearSearch(int target)
	{
		long start = System.nanoTime();
		
		boolean found = false;
		
		for(int i = 0;i<arr.length;i++)
		{
			
			if(target == arr[i])
				found = true;
		}
		
		long end = System.nanoTime();
		
		long time = end - start;

		System.out.println("Time of linear search " + time);
		
		System.out.println(" found = " + found);
		
	}
	
	boolean BS(int target, int start , int end)
	{
		int mid = start + (end - start);
		if(start > end)
			return false;
		
		if(target == arr[mid])
			return true;
			
		if(arr[mid] > target)
			return BS(target, start , mid -1);
		else 
			return BS(target, mid + 1 , end);
			
	}
	
	
	boolean BinarySearch(int target)
	{
		long start = System.nanoTime();
		
		boolean f = BS(target, 0 , arr.length -1);
		
		long end = System.nanoTime();
		
		long time = end - start;

		System.out.println("Time of Binary Search " + time + f);
		
		return f;
	}
	

	
	
	
	
}




