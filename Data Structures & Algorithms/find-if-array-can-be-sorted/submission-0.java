class Solution {
    public boolean canSortArray(int[] nums) {
        int n = nums.length, prev = 0;

        for (int i = 0; i < n;) {
            int j = i, mn = nums[i], mx = nums[i];

            while (j < n && Integer.bitCount(nums[j]) == Integer.bitCount(nums[i])) {
                mn = Math.min(mn, nums[j]);
                mx = Math.max(mx, nums[j]);
                j++;
            }

            if (prev > mn) return false;
            prev = mx;
            i = j;
        }

        return true;
    }
}