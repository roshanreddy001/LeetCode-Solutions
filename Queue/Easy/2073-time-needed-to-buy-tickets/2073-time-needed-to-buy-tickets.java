class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q=new ArrayDeque<>();
        int count=0;
        for(int i=0;i<tickets.length;i++){
            q.offer(i);
        }
        int[] arr=new int[tickets.length];
        for(int i=0;i<tickets.length;i++){
            arr[i]=tickets[i];
        }
        while(q.contains(k)){
            int x=q.poll();
            arr[x]--;
            count++;
            if(arr[k]==0){
                return count;
            }
            if(arr[x]!=0){
                q.offer(x);
            }
        }
        return count;
    }
}
