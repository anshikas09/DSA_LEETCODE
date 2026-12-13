class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int idx =-1;
        //break point 
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                idx=i;
                break;
            }
        }
        //next greater
        if(idx!=-1){
            for(int i=n-1;i>=0;i--){
                if(nums[i]>nums[idx]){
                    int temp=nums[i];
                    nums[i]=nums[idx];
                    nums[idx]=temp;
                    break;
                }
            }
        }
        // reverse remaining 
        int l = idx+1;
        int r = n-1;
        while(l<r){
            int temp = nums[l];
            nums[l]=nums[r];
            nums[r]=temp;
            l++;
            r--;
        }
    }
}