import java.util.*;

class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> str = new Stack<>();

        for (String i : operations) {
            if (i.equalsIgnoreCase("C")) {
                str.pop();
            } else if (i.equalsIgnoreCase("D")) {
                int x = str.peek() * 2;
                str.push(x);
            } else if (i.equals("+")) {
                int x = str.peek();
                int y = str.get(str.size() - 2);

                str.push(x + y);

            } else {
                str.push(Integer.parseInt(i));
            }
        }
        int sum=0;
        while(!str.isEmpty()){
            sum+=str.pop();
        }
        return sum;
    }
}
