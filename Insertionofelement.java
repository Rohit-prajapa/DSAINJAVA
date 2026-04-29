public class Insertionofelement {
    public static void main(String[] args) {
        int[] arr=new int[10];
        arr[0]=10;
        arr[1]=3;
        arr[2]=56;
        arr[3]=78;
        arr[4]=90;
        arr[5]=99;
        for(int i=arr.length-1; i>2; i--){
            arr[i]=arr[i-1];
        }
        arr[2]=30;
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
