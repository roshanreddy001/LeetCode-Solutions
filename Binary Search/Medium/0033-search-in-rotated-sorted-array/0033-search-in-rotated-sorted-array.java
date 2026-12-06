class Solution {
    public static boolean isSorted(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                return false;
            }
        }
        return true;
    }
    public int helper(int[] nums, int left,int right,int target,boolean condition){
        if(condition){   
            if(left>right){
                return -1;
            }
            int mid=left+(right-left)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if (nums[mid]>target){
                right=mid-1;
                return helper(nums,left,right,target,condition);
            }
            else{
                left=mid+1;
                return helper(nums,left,right,target,condition);
            }
        }else{
            for(int i=0;i<=right;i++){
                if(nums[i]==target){
                    return i;
                }
            }
            return -1;
        }
    }
    public int search(int[] nums, int target) {
        //Arrays.sort(nums);
        boolean x=isSorted(nums);
        return helper(nums,0,nums.length-1,target,x);
    }
}
