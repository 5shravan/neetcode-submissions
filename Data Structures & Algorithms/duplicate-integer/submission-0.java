class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer>b=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(b.contains(nums[i])){
                return true;
            }
            b.add(nums[i]);
        }
        return false;
    }
}