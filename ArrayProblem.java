
import java.util.*;

public class ArrayProblems {

    public static int findMissing(int[] arr, int n) {
        int sum = n * (n + 1) / 2;
        int arrSum = 0;
        for (int num : arr) arrSum += num;
        return sum - arrSum;
    }

    public static void rotate(int[] arr, int k) {
        int n = arr.length;
        k %= n;
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }

    private static void reverse(int[] arr, int l, int r) {
        while (l < r) {
            int t = arr[l];
            arr[l++] = arr[r];
            arr[r--] = t;
        }
    }

    public static void moveZeroes(int[] arr) {
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
                j++;
            }
        }
    }

    public static int maxSubArray(int[] arr) {
        int max = arr[0], sum = 0;
        for (int num : arr) {
            sum += num;
            max = Math.max(max, sum);
            if (sum < 0) sum = 0;
        }
        return max;
    }

    public static int[] twoSum(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int diff = target - arr[i];
            if (map.containsKey(diff)) return new int[]{map.get(diff), i};
            map.put(arr[i], i);
        }
        return new int[]{-1, -1};
    }

    public static List<Integer> findDuplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> dup = new HashSet<>();
        for (int num : arr) {
            if (!seen.add(num)) dup.add(num);
        }
        return new ArrayList<>(dup);
    }

    public static List<Integer> majorityElement(int[] nums) {
        int c1 = 0, c2 = 0, e1 = 0, e2 = 1;
        for (int num : nums) {
            if (num == e1) c1++;
            else if (num == e2) c2++;
            else if (c1 == 0) { e1 = num; c1 = 1; }
            else if (c2 == 0) { e2 = num; c2 = 1; }
            else { c1--; c2--; }
        }
        c1 = c2 = 0;
        for (int num : nums) {
            if (num == e1) c1++;
            else if (num == e2) c2++;
        }
        List<Integer> res = new ArrayList<>();
        if (c1 > nums.length / 3) res.add(e1);
        if (c2 > nums.length / 3) res.add(e2);
        return res;
    }

    public static void sort012(int[] arr) {
        int l = 0, m = 0, h = arr.length - 1;
        while (m <= h) {
            if (arr[m] == 0) swap(arr, l++, m++);
            else if (arr[m] == 1) m++;
            else swap(arr, m, h--);
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    public static int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE, profit = 0;
        for (int p : prices) {
            min = Math.min(min, p);
            profit = Math.max(profit, p - min);
        }
        return profit;
    }

    public static int trap(int[] height) {
        int l = 0, r = height.length - 1, lm = 0, rm = 0, w = 0;
        while (l < r) {
            if (height[l] < height[r]) {
                if (height[l] >= lm) lm = height[l];
                else w += lm - height[l];
                l++;
            } else {
                if (height[r] >= rm) rm = height[r];
                else w += rm - height[r];
                r--;
            }
        }
        return w;
    }

    public static int maxProduct(int[] nums) {
        int max = nums[0], min = nums[0], res = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int temp = max;
            max = Math.max(nums[i], Math.max(max * nums[i], min * nums[i]));
            min = Math.min(nums[i], Math.min(temp * nums[i], min * nums[i]));
            res = Math.max(res, max);
        }
        return res;
    }

    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int l = i + 1, r = nums.length - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum == 0) {
                    res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    while (l < r && nums[l] == nums[l + 1]) l++;
                    while (l < r && nums[r] == nums[r - 1]) r--;
                    l++;
                    r--;
                } else if (sum < 0) l++;
                else r--;
            }
        }
        return res;
    }

    public static int countOccurrences(int[] arr, int target) {
        return upper(arr, target) - lower(arr, target);
    }

    private static int lower(int[] arr, int t) {
        int l = 0, r = arr.length;
        while (l < r) {
            int m = (l + r) / 2;
            if (arr[m] < t) l = m + 1;
            else r = m;
        }
        return l;
    }

    private static int upper(int[] arr, int t) {
        int l = 0, r = arr.length;
        while (l < r) {
            int m = (l + r) / 2;
            if (arr[m] <= t) l = m + 1;
            else r = m;
        }
        return l;
    }

    public static void merge(int[] arr1, int[] arr2) {
        int n = arr1.length, m = arr2.length;
        int gap = (n + m + 1) / 2;
        while (gap > 0) {
            int i = 0, j = gap;
            while (j < n + m) {
                int a = (i < n) ? arr1[i] : arr2[i - n];
                int b = (j < n) ? arr1[j] : arr2[j - n];
                if (a > b) {
                    if (i < n && j < n) swap(arr1, i, j);
                    else if (i < n) {
                        int t = arr1[i];
                        arr1[i] = arr2[j - n];
                        arr2[j - n] = t;
                    } else swap(arr2, i - n, j - n);
                }
                i++;
                j++;
            }
            if (gap == 1) break;
            gap = (gap + 1) / 2;
        }
    }

    public static void main(String[] args) {}
}
