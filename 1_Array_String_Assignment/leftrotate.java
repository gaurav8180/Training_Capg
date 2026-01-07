public abstract class leftrotate {
    public static void main(String[] args) {
        int[] arr={1, 2, 3, 4, 5};
        int n=2; 
        leftRotate(arr,n);
        for (int num:arr) {
            System.out.print(num + " ");
        }
    }
    static void leftRotate(int[] arr, int n) {
        int len = arr.length;
        n=n %len; 
        reverse(arr,0,len-1);
        reverse(arr,0,len-1-n);
        reverse(arr,len-n,len-1);
    }
    static void reverse(int []arr,int start,int end ){
        // int start=0;
        // int end =n;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
}
