class Solution {

    public String reverseWords(String s) {
        s = s.trim();

        if (s.isEmpty()) {
            return "";
        }

        String[] arr=s.split("\\s+");
        
        int a=0;
        int b=arr.length-1;
        while(a<b){
            String temp=arr[a];
            arr[a]=arr[b];
            arr[b]=temp;

            a++;
            b--;
        }

        return String.join(" ",arr);
    }
}
