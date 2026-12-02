class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {

        int max = Integer.MIN_VALUE;

        // Find maximum
        for (int num : candies) {
            if (num > max) {
                max = num;
            }
        }

        List<Boolean> output = new ArrayList<>();

        // Compare each kid
        for (int num : candies) {
            output.add(num + extraCandies >= max);
        }

        return output;
    }
}