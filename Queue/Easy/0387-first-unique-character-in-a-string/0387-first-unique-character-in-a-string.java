class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character ,Integer> count=new HashMap<>();
        for(int i =0;i<s.length();i++){
            count.put(s.charAt(i),count.getOrDefault(s.charAt(i),0)+1);
        }

        count.forEach((k,v)->System.out.println(k+"->"+v));

        for(int i =0;i<s.length();i++){
            if(count.get(s.charAt(i))==1){
                return s.indexOf(s.charAt(i));
            }
        }

        return -1;
    }
}
