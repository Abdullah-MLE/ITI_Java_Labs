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
