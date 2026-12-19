class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        int arr[]= new int [k];
        for (int i=0; i<k; i++){
            arr[i]= nums[n-k+i];
        }
        for (int i=n-1; i>=0; i--){
            if (i>=k){
                nums[i]=nums[i-k];
            }
            else{
                nums[i]=arr[i];
            }
        }
    }
}