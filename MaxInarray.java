public class MaxInarray {
    static int Max(int arr[]){
        int mx=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>mx) mx=arr[i];
        }
        return mx;
    }
    public static void main(String[] args) {
        int [] arr={5,8,9,34,65};

        System.out.println(Max(arr));
    }
}
