class Solution {
    public int secondHighest(String s) {
        int maxDigit = -1;
        int secondMaxDigit = -1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int digit = c - '0';
                if (digit > maxDigit) {
                    secondMaxDigit = maxDigit;
                    maxDigit = digit;
                } else if (digit > secondMaxDigit && digit < maxDigit) {
                    secondMaxDigit = digit;
                }
            }
        }
        return secondMaxDigit;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna