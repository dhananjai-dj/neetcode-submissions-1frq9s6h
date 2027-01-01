class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int p = 0;
        int low = 0;
        int high = n - 1;
        while (p <= high) {
            if (nums[p] == 1) {
                p++;
            } else if (nums[p] == 2) {
                nums[p] = nums[high];
                nums[high--] = 2;
            } else if (nums[p] == 0) {
                nums[p] = nums[low];
                nums[low] = 0;
                low++;
                p++;
            }
        }
    }
}