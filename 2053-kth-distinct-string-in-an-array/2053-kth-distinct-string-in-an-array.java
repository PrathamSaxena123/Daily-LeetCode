class Solution {
    public String kthDistinct(String[] arr, int k) {
        java.util.Map<String, Integer> count = new java.util.HashMap<>();
        for (String s : arr) {
            count.merge(s, 1, Integer::sum);
        }
        for (String s : arr) {
            if (count.get(s) == 1 && --k == 0) {
                return s;
            }
        }
        return "";
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna