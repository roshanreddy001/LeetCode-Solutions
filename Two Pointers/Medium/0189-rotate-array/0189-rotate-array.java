class Solution {
    public void reversalhelper(int[] nums,int a,int b){
        while(a<b){
            int temp=nums[a];
            nums[a]=nums[b];
            nums[b]=temp;
            a++;
            b--;
        }
    }
    public void rotate(int[] nums, int k) {
        if (nums.length == 0) return;
        k=k%nums.length;
        if(k==0){
            return;
        }
        reversalhelper(nums,0,nums.length-1);
        
        reversalhelper(nums,0,k-1);

        reversalhelper(nums,k,nums.length-1);
    }
}
