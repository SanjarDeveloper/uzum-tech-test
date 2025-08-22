package Task4;

import java.util.Arrays;

public class TwoPointers {
    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 2, 2, 3, 3, 3, 3};
        int length = removeDuplicates(arr);

        int[] result = Arrays.copyOf(arr, length);
        System.out.println(Arrays.toString(result));
    }

    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int i = 0;
        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }
        return i + 1;
    }
}
