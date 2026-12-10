class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indices = new HashMap<>();
        for (int i = 0; i < nums.length; i++) indices.put(nums[i], i);

        for (int[] op : operations) {
            int i = indices.remove(op[0]);
            nums[i] = op[1];
            indices.put(nums[i], i);
        }

        return nums;
    }
}