import java.util.TreeSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        TreeSet<Integer> seen = new TreeSet<>();

        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }

        return false;
    }
}