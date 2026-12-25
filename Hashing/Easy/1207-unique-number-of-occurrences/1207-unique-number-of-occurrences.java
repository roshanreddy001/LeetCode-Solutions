class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        HashSet<Integer> hs=new HashSet<>();

        for(int i :arr){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        for(Integer value :hm.values()){
            if(hs.contains(value)){
                return false;
            }
            hs.add(value);
        }
        return true;

    }
}
