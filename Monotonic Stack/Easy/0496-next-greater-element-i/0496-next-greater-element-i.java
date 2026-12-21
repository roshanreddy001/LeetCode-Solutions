class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];
        HashMap<Integer, Integer> helper = new HashMap();

        Arrays.fill(result, -1);

        for (int i = 0; i < nums2.length; i++) {
            helper.put(nums2[i], -1);
        }

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < nums2.length; i++) {
            while (!st.isEmpty() && nums2[st.peek()] < nums2[i]) {
                int index = st.pop();
                helper.put(nums2[index], nums2[i]);
            }
            st.push(i);
        }
        for (int i = 0; i < nums1.length; i++) {
            result[i] = helper.get(nums1[i]);
        }
        return result;
    }
}
