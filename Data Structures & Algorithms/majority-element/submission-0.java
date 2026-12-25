class Solution {
    public int majorityElement(int[] nums) {
        int count=1;
        int majority=0;
        Arrays.sort(nums);
        if (nums.length<2) {
            majority=nums[0];
            return majority;
        }
        for (int i=0; i<nums.length-1; i++){
            if (nums[i]==nums[i+1]){
                count++;
                if (count>nums.length/2){
                    majority=nums[i];
                    break;
                }
            }
            else{
                count=1;
            }
        }
        return majority;
    }
}