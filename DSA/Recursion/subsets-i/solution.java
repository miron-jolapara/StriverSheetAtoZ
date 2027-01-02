class Solution {
    public List<Integer> subsetSums(int[] nums) {
        List<Integer> result = new ArrayList<>();
        backtrack(nums, 0, 0, result);
        return result;
    }

    private void backtrack(int[] nums, int index, int sum,
                           List<Integer> result) {
        if (index == nums.length) {
            result.add(sum);
            return;
        }

        // Include current element
        backtrack(nums, index + 1, sum + nums[index], result);

        // Exclude current element
        backtrack(nums, index + 1, sum, result);
    }
}