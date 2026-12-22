class Solution {
    public int maxScoreSightseeingPair(int[] values) {
        int n = values.length;
        int result = 0;
        int max = values[0];

        for (int i = 1; i < n; i++) {

            result = Math.max(result, max + values[i] - i);

            max = Math.max(max, values[i] + i);
        }

        return result;
    }
}