

public class Arraysorting {
    public static void main(String[] args) {
        String arr[]={"java","pyhton","pascal","smallest","ada","basic"};
        java.util.Arrays.sort(arr);

        for(String x:arr){
            System.out.print(x+" ");
        }
        System.out.println();
    }
}
