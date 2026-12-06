class Solution {
    public int[] merge(int[] a,int an,int[] b,int bn){
        int i=0;
        int j=0;
        int[] arr=new int[an+bn];
        int arrpointer=0;
        while(i<an&&j<bn){
                if(a[i]<=b[j]){
                        arr[arrpointer++]=a[i++];
                }else {
                        arr[arrpointer++]=b[j++];
                }
        }
        while(j<bn){
                arr[arrpointer++]=b[j++];
        }
        while(i<an){
               arr[arrpointer++]=a[i++];

        }
        for(int num=0;num<arr.length;num++){
                a[num]=arr[num];
        }
        return a;
    }
}
