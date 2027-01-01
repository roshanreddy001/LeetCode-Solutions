class Solution {
    
    public String reverseWords(String s) {
        String[] arr=s.split(" ");
        // for(String a:arr){
        //     System.out.print(a+" ");
        // }

        for(int i =0;i<arr.length;i++){
            String temp=arr[i];
            arr[i]=new StringBuilder(temp).reverse().toString();
        }
        return String.join(" ",arr);
    }
}
