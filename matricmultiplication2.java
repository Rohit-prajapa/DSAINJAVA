public class matricmultiplication2 {
    public static void main(String[] args) {
        int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
        int brr[][]={{3,4,5},{2,8,9},{6,7,4}};

        int crr[][]=new int[3][3];

        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                for(int k=0; k<3; k++){
                    crr[i][j]+=arr[i][k]*brr[k][j];
                }
            }
        }
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                System.out.print(crr[i][j]+" ");
            }
            System.out.println(); 
        }
    }
}
