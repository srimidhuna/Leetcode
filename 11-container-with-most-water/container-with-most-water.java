class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int l=0;
        int r=n-1;
        int h,length,area,max=0;
        while(l<r){
            h=Math.min(height[l],height[r]);
            length=r-l;
            area=h*length;
            if(max<area){
                max=area;
            }
            if(height[l]<=height[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return max; 
    }
}