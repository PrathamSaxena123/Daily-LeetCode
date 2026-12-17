class Solution {
    public int longestArithmetic(int[] nums) {
        int size = nums.length;
        if (size <= 2) return size;
        int[] pref = new int[size];
        int[] suff = new int[size];
        java.util.Arrays.fill(pref, 2);
        java.util.Arrays.fill(suff, 2);
        pref[0] = 1;
        suff[size - 1] = 1;
        for (int idx = 2; idx < size; idx++) {
            if (nums[idx] - nums[idx - 1] == nums[idx - 1] - nums[idx - 2]) {
                pref[idx] = pref[idx - 1] + 1;
            }
        }
        for (int idx = size - 3; idx >= 0; idx--) {
            if (nums[idx + 1] - nums[idx] == nums[idx + 2] - nums[idx + 1]) {
                suff[idx] = suff[idx + 1] + 1;
            }
        }
        int best = Math.max(suff[1] + 1, pref[size - 2] + 1);
        for (int idx = 1; idx < size - 1; idx++) {
            int prev = idx - 1;
            int next = idx + 1;
            best = Math.max(best, Math.max(pref[prev] + 1, suff[next] + 1));
            int gap = nums[next] - nums[prev];
            if (gap % 2 == 0) {
                int step = gap / 2;
                int total = 3;
                if (prev > 0 && nums[prev] - nums[prev - 1] == step) {
                    total += pref[prev] - 1;
                }
                if (next < size - 1 && nums[next + 1] - nums[next] == step) {
                    total += suff[next] - 1;
                }
                best = Math.max(best, total);
            }
        }
        return best;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna