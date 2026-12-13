import java.util.*;
class RecentCounter {
    Queue<Integer> queue;
    public RecentCounter() {
        queue=new ArrayDeque();
    }
    
    public int ping(int t) {
        int count=0;
        queue.offer(t);
        for(int i:queue){
            if(i<(t-3000)){
                queue.poll();
            }else{
                count++;
            }
        }
        return count;
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */
