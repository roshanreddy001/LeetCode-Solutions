class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> st = new Stack<>();
        int popindex = 0;
        for (int i = 0; i < pushed.length; i++) {
            st.push(pushed[i]);
            if (st.peek() == popped[popindex]) {
                while (!st.isEmpty() && st.peek() == popped[popindex]) {
                    st.pop();
                    popindex++;
                }
            }
        }
        if (popindex == popped.length && st.isEmpty()) {
            return true;
        }
        return false;
    }
}
