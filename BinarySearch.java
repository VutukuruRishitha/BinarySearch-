import java.util.Arrays;

public class BinarySearch {

    // Binary search method
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;  // prevents overflow

            if (nums[mid] == target) {
                return mid;  // target found
            } else if (nums[mid] < target) {
                left = mid + 1;   // search right half
            } else {
                right = mid - 1;  // search left half
            }
        }

        return -1; // target not found
    }

    // Main method to test the binary search
    public static void main(String[] args) {
        BinarySearch sol = new BinarySearch();

        int[] nums = {1, 3, 5, 7, 9, 11}; // sorted array
        int target = 7;

        int index = sol.search(nums, target);

        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Target: " + target);
        System.out.println("Index of target: " + index);
    }
}