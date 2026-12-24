class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int max = Arrays.stream(piles).max().getAsInt();
        int right = max;
        int result = 0;

        while (left <= right) {
            int mid = (left + right) / 2;
            long totalTime = 0;
            for (int pile : piles) {
                totalTime += (long) Math.ceil((double) pile / mid);
            }
            if (totalTime <= h) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return result;
    }
}
