class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = Integer.MIN_VALUE;

        List al = new ArrayList();
        for (int i : candies) {
            if (max < i) {
                max = i;
            }
        }

        for (int i : candies) {
            if (i + extraCandies >= max) {
                al.add(true);
            } else {
                al.add(false);
            }
        }

        return al;
    }
}