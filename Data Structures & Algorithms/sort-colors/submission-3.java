class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int p1 = 0;
        int p2 = 0;
        int p3 = n - 1;
        while (p1 <= p3) {
            if (nums[p1] == 1) {
                p1++;
            } else if (nums[p1] == 2) {
                nums[p1] = nums[p3];
                nums[p3--] = 2;
            } else if (nums[p1] == 0) {
                nums[p1] = nums[p2];
                nums[p2] = 0;
                p2++;
                p1++;
            }
        }
    }
}