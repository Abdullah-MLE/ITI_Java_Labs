import java.util.*;

class Main {
    public static void main(String args[]) {
        System.out.println("Hello from java");
        /*
         * int x=args.length;
         * if(x>0){
         * for(int i=0;i<args.length;i++){
         * System.out.println(args[i]);
         * }
         * 
         * }else{
         * System.out.println("Empty");}
         * }
         */

        int arr[] = new int[10000];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }

        // Linear search
        Scanner t = new Scanner(System.in);
        System.out.println("Enter a number to search for:");
        int number = t.nextInt();

        long startTime = System.nanoTime();
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            /*
             * if(arr[i]>max){
             * max=arr[i];
             */
            if (arr[i] == number) {
                System.out.println(i);
            }
        }

        // System.out.println(max);
        long endTime = System.nanoTime();
        long timeTaken = (endTime - startTime);
        System.out.println(timeTaken);

        // Binary search
        int mid;
        int low = 0;
        int high = arr.length - 1;

        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number to search for:");
        int target = s.nextInt();
        long startTime2 = System.nanoTime();

        while (low <= high) {
            mid = low + (high - low) / 2;
            if (target == arr[mid]) {
                System.out.println(mid);
                break;
            } else if (target > arr[mid]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        long executionTime = System.nanoTime();
        long binarysearchTime = executionTime - startTime2;
        System.out.println(binarysearchTime);

    }

}
