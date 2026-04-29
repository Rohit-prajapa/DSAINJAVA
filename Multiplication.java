
import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int[][] arr={{1,2,3},{4,5,6}};

        int[][] brr={{1,3},{4,5},{4,5}};

        int[][] crr=new int[2][2];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<brr[0].length; j++){
                for(int k=0; k<arr[0].length; k++){
                    crr[i][j]+=arr[i][k]*brr[k][j];
                }
            }
        }
        for(int i=0; i<crr.length; i++){
            for(int j=0; j<crr[0].length; j++){
                System.out.print(crr[i][j]+" ");
            }
            System.out.println();
        }

    }
}
