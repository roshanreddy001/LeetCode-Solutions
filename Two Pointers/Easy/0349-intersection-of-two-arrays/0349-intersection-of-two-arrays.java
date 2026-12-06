class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> hs=new HashSet<>();
        for(int i:nums1){
            hs.add(i);
        }
        HashSet<Integer> hs2=new HashSet<>();
        for(int i:nums2){
            hs2.add(i);
        }
        ArrayList<Integer> al=new ArrayList<>();
        int p=0;
        for(int i:hs){
            if(hs2.contains(i)){
               al.add(i);
            }
        }
        int[] ans = new int[al.size()];
        for (int i = 0; i < al.size(); i++) {
            ans[i] = al.get(i);
        }
        return  ans;
    }
}
