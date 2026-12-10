class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indices = new HashMap<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            indices.put(nums[i], i);
        }

        for (int[] op : operations) {
            int i = indices.get(op[0]);
            nums[i] = op[1];
            indices.put(nums[i], i);
        }

        return nums;
    }
}