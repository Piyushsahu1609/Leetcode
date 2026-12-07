class Solution {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer,Integer> seen = new HashMap <>();
        for(int i = 0; i<nums.length; i++){
            int value = nums[i];
            if(seen.containsKey(value)){
                return true;
            }
            seen.put(nums[i],i);
            

        }
                return false;
            }
        
    }
