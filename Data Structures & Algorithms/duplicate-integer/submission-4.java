class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> hsnum = new HashSet<>();

        for (int i : nums) {
            if (hsnum.contains(i)) {
                return true;
            }
            hsnum.add(i);
        }

        return false;
    }
}
