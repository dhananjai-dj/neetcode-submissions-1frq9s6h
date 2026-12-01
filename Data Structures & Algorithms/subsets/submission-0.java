class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        addSet(nums, result, subset, 0);
        return result;
    }
    private void addSet(int[] nums, List<List<Integer>> result, List<Integer> subset, int i) {
        if (i == nums.length) {
            result.add(new ArrayList<>(subset));
            return;
        }
        addSet(nums, result, subset, i + 1);

        subset.add(nums[i]);
        addSet(nums, result, subset, i + 1);

        subset.remove(subset.size() - 1);
    }
}
