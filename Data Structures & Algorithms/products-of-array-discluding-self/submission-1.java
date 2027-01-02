class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        int[] sufix = new int[n + 1];
        prefix[0] = sufix[n] = 1;
        for (int i = 1; i <= n; i++) {
            prefix[i] = nums[i - 1] * prefix[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            sufix[i] = nums[i] * sufix[i + 1];
        }
        int result[] = new int[n];
        int i = 0;
        for (int k = 0; k < n; k++) {
            result[k] = prefix[i] * sufix[++i];
        }
        return result;
    }
}
