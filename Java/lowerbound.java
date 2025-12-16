public class lowerbound {

    public static int lowerBound(int[] arr, int target) {
        int start = 0;
        int right = arr.length - 1;
        int lower = arr.length;

        while (start <= right) {
            int mid = start + (right - start) / 2;

            if (arr[mid] >= target) {
                lower = mid;
                right = mid - 1;
            } else { // arr[mid] < target
                start = mid + 1;
            }
        }
        return lower;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9};
        int target = 6;

        System.out.println(lowerBound(arr, target)); // prints 3
    }
}
