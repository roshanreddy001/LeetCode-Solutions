class Solution {
    public int HelperSearchInsert(int[] nums,int left,int right,int target){
        if(left>right){
            return left;
        }
       int mid=left+(right-left)/2;
       if(nums[mid]==target){
        return mid;
       } 
       else if(nums[mid]>target){
        right=mid-1;
        return HelperSearchInsert(nums,left,right,target);
       }
       else{
        left=mid+1;
        return HelperSearchInsert(nums,left,right,target);
       }
    }
    public int searchInsert(int[] nums, int target) {
        int start=0;
        int end=nums.length;
        return HelperSearchInsert(nums,start,end-1,target);
    }
}
