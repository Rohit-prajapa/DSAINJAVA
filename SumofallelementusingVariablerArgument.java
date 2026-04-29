public class SumofallelementusingVariablerArgument {
    static int sum(int ...arr){
        if(arr.length==0) return 0;
        int sum=0;
        for(int i=0; i<arr.length; i++){
            sum=sum+arr[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(sum());
        System.out.println(sum(10,20));
        System.out.println(sum(10,20,30));
    }
}
