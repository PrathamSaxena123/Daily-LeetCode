import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int cheapest = Integer.MAX_VALUE;
        int maxFactor = 0;

        for (int[] item : items) {
            cheapest = Math.min(cheapest, item[1]);
            maxFactor = Math.max(maxFactor, item[0]);
        }

        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        int[] multiples = new int[maxFactor + 1];
        for (int i = 1; i <= maxFactor; i++) {
            if (freq[i] > 0) {
                for (int j = i; j <= maxFactor; j += i) {
                    multiples[i] += freq[j];
                }
            }
        }

        List<int[]> candidates = new ArrayList<>();
        for (int[] item : items) {
            int gain = multiples[item[0]] - 1;
            if (gain > 0 && (long) item[1] < 2L * cheapest) {
                candidates.add(new int[]{item[1], gain});
            }
        }

        candidates.sort((a, b) -> Integer.compare(a[0], b[0]));

        long rem = budget;
        long total = 0;

        for (int[] cand : candidates) {
            long price = cand[0];
            long gain = cand[1];
            long take = Math.min(gain, rem / price);
            total += take * 2;
            rem -= take * price;
            if (rem < price) {
                break;
            }
        }

        total += rem / cheapest;
        return (int) total;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna