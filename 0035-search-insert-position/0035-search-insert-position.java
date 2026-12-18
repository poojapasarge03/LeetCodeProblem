class Solution {
    public int searchInsert(int[] nums, int target) {
        ArrayList al = new ArrayList();

        for(int i = 0; i<nums.length; i++)
        {
            al.add(nums[i]);
        }

        al.add(target);

        Collections.sort(al);

        int indx = al.indexOf(target);

        return indx;
    }
}