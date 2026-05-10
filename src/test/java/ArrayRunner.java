/*
import java.util.*;

public class ArrayRunner {

// Scanner sc = new Scanner(System.in);
//System.out.print("Enter size: ");
//    int n = sc.nextInt();
//
//    int[] arr = new int[n];
//
//for (int i = 0; i < n; i++) {
//        arr[i] = sc.nextInt();
//    }
    // 1. Max element
        public int maxElement(int[] arr) {
        int max = arr[0];
        for (int n : arr) max = Math.max(max, n);
        return max;
    }

    // 2. Min element
        public int minElement(int[] arr) {
        int min = arr[0];
        for (int n : arr) min = Math.min(min, n);
        return min;
    }

    // 3. Sum
        public int sum(int[] arr) {
        int s = 0;
        for (int n : arr) s += n;
        return s;
    }

    // 4. Average
        public static double average(int[] arr) {
        return (double) sum(arr) / arr.length;
    }

    // 5. Count even numbers
        public static int countEven(int[] arr) {
        int count = 0;
        for (int n : arr) if (n % 2 == 0) count++;
        return count;
    }

    // 6. Reverse array
        public static void reverse(int[] arr) {
        int l = 0, r = arr.length - 1;
        while (l < r) {
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++; r--;
        }
    }

    // 7. Search element
        public static int search(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++)
            if (arr[i] == key) return i;
        return -1;
    }

    // 8. Remove duplicates
        public static int[] removeDuplicates(int[] arr) {
        return Arrays.stream(arr).distinct().toArray();
    }

    // 9. Sort
        public static void sort(int[] arr) {
        Arrays.sort(arr);
    }

    // 10. Second largest
        public static int secondLargest(int[] arr) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int n : arr) {
            if (n > first) {
                second = first;
                first = n;
            } else if (n > second && n != first) {
                second = n;
            }
        }
        return second;
    }

    // 11. Two sum
        public static boolean twoSum(int[] arr, int target) {
        Set<Integer> set = new HashSet<>();
        for (int n : arr) {
            if (set.contains(target - n)) return true;
            set.add(n);
        }
        return false;
    }

    // 12. Kadane’s algorithm
        public static int maxSubArray(int[] arr) {
        int max = arr[0], curr = arr[0];
        for (int i = 1; i < arr.length; i++) {
            curr = Math.max(arr[i], curr + arr[i]);
            max = Math.max(max, curr);
        }
        return max;
    }
//
//    // 13. Merge sorted arrays
//    static void merge(int[] a, int[] b) {
//        for (int i = 0; i < b.length; i++) {
//            a[a.length - 1] = b[i];
//            Arrays.sort(a);
//        }
//    }

    // 14. Missing number (1 to n)
        public static int missingNumber(int[] arr, int n) {
        int sum = n * (n + 1) / 2;
        for (int num : arr) sum -= num;
        return sum;
    }

    // 15. Find duplicate
        public static int findDuplicate(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int n : arr) {
            if (!set.add(n)) return n;
        }
        return -1;
    }

    // 16. Rotate array
        public static void rotate(int[] arr, int k) {
        k = k % arr.length;
        reverse(arr, 0, arr.length - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, arr.length - 1);
    }

    public static void reverse(int[] arr, int l, int r) {
        while (l < r) {
            int temp = arr[l];
            arr[l++] = arr[r];
            arr[r--] = temp;
        }
    }

    // 17. Product except self
        public int[] productExceptSelf(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        int left = 1;

        for (int i = 0; i < n; i++) {
            res[i] = left;
            left *= arr[i];
        }

        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            res[i] *= right;
            right *= arr[i];
        }

        return res;
    }

    // 18. Longest consecutive sequence
        public static int longestConsecutive(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int n : arr) set.add(n);

        int longest = 0;
        for (int n : set) {
            if (!set.contains(n - 1)) {
                int length = 1;
                while (set.contains(n + length)) length++;
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }

    // 19. Trapping rainwater
        public static int trap(int[] height) {
        int l = 0, r = height.length - 1;
        int leftMax = 0, rightMax = 0, water = 0;

        while (l < r) {
            if (height[l] < height[r]) {
                if (height[l] >= leftMax) leftMax = height[l];
                else water += leftMax - height[l];
                l++;
            } else {
                if (height[r] >= rightMax) rightMax = height[r];
                else water += rightMax - height[r];
                r--;
            }
        }
        return water;
    }

    // 20. Subarray with given sum
        public static boolean    subarraySum(int[] arr, int target) {
        int sum = 0;
        Set<Integer> set = new HashSet<>();
        set.add(0);

        for (int n : arr) {
            sum += n;
            if (set.contains(sum - target)) return true;
            set.add(sum);
        }
        return false;
    }

    public static void main(String[] args) {


        int[] arr = {2, 7, 11, 15, 2, 4};

        System.out.println("Max: " + maxElement(arr));
        System.out.println("Min: " + minElement(arr));
        System.out.println("Sum: " + sum(arr));
        System.out.println("Average: " + average(arr));
        System.out.println("Even Count: " + countEven(arr));

        reverse(arr);
       // System.out.println("Reversed: " + Arrays.toString(arr));

        System.out.println("Search 11: " + search(arr, 11));
        System.out.println("Second Largest: " + secondLargest(arr));
        System.out.println("Two Sum (9): " + twoSum(arr, 9));
        System.out.println("Max Subarray: " + maxSubArray(arr));
    }
}*/
