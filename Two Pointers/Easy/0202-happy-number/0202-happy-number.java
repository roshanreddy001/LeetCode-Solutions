import java.util.*;

class Solution {
    public int helper(int n){
        int sum=0;
        while(n>0){
            int temp=n%10;
            sum+=Math.pow(temp,2);
            n=n/10;
        }
        System.out.println(sum);
        return sum;
    }
    public boolean isHappy(int n) { 
        HashMap<Integer,Integer> hm=new HashMap<>();

        while(!hm.containsKey(n)){
            hm.put(n,1);
            n=helper(n);
            if(n==1){
                return true;
            }
        }
        return false;
    }
}
