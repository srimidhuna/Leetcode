class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        int l=0;
        int r=1;
        for(int i=0;i<n&&r<n;i++){
            if(nums[l]==0){
                if(nums[r]!=0){
                    int temp=nums[l];
                    nums[l]=nums[r];
                    nums[r]=temp;
                    l++;
                    r++;
                }   
                else if(nums[r]==0){
                    r++;
                } 
            }
            else {
                l++;
                r++;
            }
        }
        System.out.print(nums);
    }
}