class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Comparator<Integer> cmp = ((a, b) -> nums[a] == nums[b] ? 
            Integer.compare(a, b) : Integer.compare(nums[a], nums[b]));
        TreeSet<Integer> lo = new TreeSet<>(cmp);
        
        List<Integer> res = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (i >= k) lo.remove(i - k);
            lo.add(i);
            // System.out.println();
            // for (int j : lo) System.out.print(nums[j] + " ");
            // System.out.println();
            if (i >= k - 1) {
                res.add(nums[lo.last()]);
            }
        }

        int[] ans = new int[res.size()];
        for (int i = 0; i < res.size(); i++) ans[i] = res.get(i);
        return ans;
    }
}