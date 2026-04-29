public class CalculateDiscountusingvariable {
    static double  discount(double ...arr){
        double  sum=0;
        for(int i=0; i<arr.length; i++){
            sum=sum+arr[i];
        }
        if(sum>500){
            sum=sum*0.1;
        }
        else if(sum>=500 && sum<=1000){
            sum=sum*0.2;
        }
        else{
            sum=sum*0.5;
        }
        return sum;
    }
    public static void main(String[] args) {
      System.out.println(  discount(10,20,40));
    }
}
