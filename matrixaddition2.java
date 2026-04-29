public class matrixaddition2 {
    public static void main(String[] args) {
        int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
        int brr[][]={{3,4,5},{1,7,8},{9,4,3}};

        int crr[][]=new int[3][3];

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                crr[i][j]=arr[i][j]+brr[i][j];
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
