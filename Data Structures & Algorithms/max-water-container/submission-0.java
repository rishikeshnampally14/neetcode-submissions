class Solution {
    public int maxArea(int[] p) {
        int maxwater=0; 
        int l=0, r=p.length-1;
        while(l<r){
            int boundary=Math.min(p[l], p[r]);
            int water =boundary*(r-l);
            if (water>maxwater){
                maxwater=water;
            }
            if (p[l]<p[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return maxwater;
    }
}