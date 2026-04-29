
import java.util.Scanner;

public class IncresesingSizeofarray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int [] arr={8,6,10,9,2};
        System.out.println(arr.length);

        int brr[]=new int[2*arr.length];
        for(int i=0; i<arr.length; i++){
            brr[i]=arr[i];
        }
        System.out.println(brr.length);
    }
}
