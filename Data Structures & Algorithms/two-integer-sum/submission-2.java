class Solution {
    public int[] twoSum(int[] nums, int target) {
        int l=0;
        while(l<nums.length){
            for(int r=0;r<nums.length;r++){
                if(l!=r && nums[l]+nums[r]==target){
                    return new int[]{l,r};
                }
                
            }
            l++;
        } 
        return new int[]{-1,-1};
    }
}
