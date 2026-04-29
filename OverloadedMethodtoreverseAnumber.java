public class OverloadedMethodtoreverseAnumber {
    static int reverse(int n){
        int rev=0;
        while(n>0){
            int ld=n%10;
            rev=rev*10+ld;
            n=n/10;
        }
        return rev;
    }
    static void reverse(int arr[]){
        for(int i=arr.length-1; i>=0; i--){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        System.out.println(reverse(273));
        int arr[]={2,4,6,8};
        reverse(arr);
    }
}
