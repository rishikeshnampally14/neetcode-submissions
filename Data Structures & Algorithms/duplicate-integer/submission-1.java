class Solution {
    public boolean hasDuplicate(int[] nums) {
        Arrays.sort(nums);
        int i=0;
        int n=nums.length;
        boolean ans=false;
        while(i<n-1){
            if (nums[i]==nums[i+1]){
                ans= true;
                break;
            }
            else {
                ans=false;
            }
            i++;
        }
        return ans;
    }
}