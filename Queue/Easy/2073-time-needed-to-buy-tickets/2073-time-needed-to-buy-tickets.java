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

/*
## **LeetCode 2073 – Key Learning: Order of Operations in Queue Simulation**

Important DSA Note

**Core concept: The order in which Queue operations are performed directly affects the correctness of the algorithm.**

### **What this problem teaches**

When simulating a Queue, follow the actual sequence of events described in the problem.

For every person's turn:

1. **Remove:** Take the person from the front using `poll()` and store their original identity in a variable.
2. **Process:** Decrease their remaining ticket count by one.
3. **Update time:** Increment the elapsed time because purchasing one ticket takes one second.
4. **Check termination:** If this person is the target person (`k`) and their remaining tickets become zero, return the elapsed time.
5. **Reinsert:** If the person still has tickets remaining, insert their original identity at the rear using `offer()`.

### **Why is the order important?**

- If you reinsert before checking completion, a person who has finished might unnecessarily return to the Queue.
- If you don't save the person's identity before removing them, you may lose track of whose ticket count needs updating.
- If you check the target's completion before purchasing their final ticket, you may return an incorrect time.
- If you reinsert a person whose tickets are zero, your simulation becomes incorrect.

### **General rule to remember**

**Queue Simulation Order**

## **Remove → Process → Update → Check → Reinsert**

Follow the real-world event sequence when translating Queue simulations into code.

**My takeaway:** In Queue problems, identifying the correct data structure is only half the work. Maintaining the correct execution order is equally important.

*/
