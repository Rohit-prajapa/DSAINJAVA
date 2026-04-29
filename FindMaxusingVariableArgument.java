public class FindMaxusingVariableArgument {
    static int max(int ...arr){
        if(arr.length==0) return Integer.MIN_VALUE;
        int mx=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>mx) mx=arr[i];
        }
        return mx;
    }
    public static void main(String[] args) {
        int c=max(10,20,30,40);
        System.out.println(c);
    }
}
