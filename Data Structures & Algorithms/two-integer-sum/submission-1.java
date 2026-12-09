class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map =  new HashMap<>();
        for (int i=0; i < nums.length; i++){
            int current = nums[i];
            int missing =  target - current;
            if (map.containsKey(missing)){
                return new int[ ] {map.get(missing),i};
            }
            map.put(current,i);
        }
        return new int[0];
    }

    // HashMap = {1=4,2=5,3=8}
}
