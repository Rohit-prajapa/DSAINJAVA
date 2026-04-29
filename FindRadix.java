

public class FindRadix {
    public static void main(String[] args) {
         String str = "1010";  // change value to test

        if (str.matches("[01]+")) {
            System.out.println("Binary Number (Radix = 2)");
        }
        else if (str.matches("[0-7]+")) {
            System.out.println("Octal Number (Radix = 8)");
        }
        else if (str.matches("[0-9]+")) {
            System.out.println("Decimal Number (Radix = 10)");
        }
        else if (str.matches("[0-9A-Fa-f]+")) {
            System.out.println("Hexadecimal Number (Radix = 16)");
        }
        else {
            System.out.println("Invalid Number");
        }

    }
}
