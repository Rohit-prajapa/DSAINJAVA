public class NestedCatch {
    public static void main(String[] args) {
        int arr[]={30,20,5,4,0};
     try{
        int c=arr[0]/arr[6];
        System.out.println(c);
        System.out.println(arr[3]);
        }
        catch(ArithmeticException e){
            System.out.println("denominator not be zero try again");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("index out of bound");

        }
        System.out.println("bye");
    }
}
