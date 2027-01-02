class Solution {
    public int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for (int i : prices) {
            if (i < min) {
                min = i;
            }
            if(i > min){
                sum += i - min;
                min = i;
            }
        }
        return sum;
    }
}