class Solution {
    public int[] shuffle(int[] nums, int n) {
        int n2 = 2 * n;
        // Pass 1: store target value in bits 10 to 19
        for (int c = 0; c < n2; c++) {
            int src = (c >> 1) + (c & 1) * n;
            nums[c] |= (nums[src] & 1023) << 10;
        }
        // Pass 2: drop original value
        for (int c = 0; c < n2; c++) {
            nums[c] >>= 10;
        }
        return nums;
    }
}