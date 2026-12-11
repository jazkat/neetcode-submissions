class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> trackDupes = new HashSet<Integer>();
        for (int num : nums) {
            if (trackDupes.contains(num)) {
                return true;
            }
            trackDupes.add(num);
        }
        return false;
    }
}