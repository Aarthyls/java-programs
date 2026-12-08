
public class BinaryToDecimal {
    public static void main(String[] args) {
        int binary = 1010;
        int decimal = 0;
        int power = 1;

        while (binary > 0) {
            int digit = binary % 10;
            decimal += digit * power;
            power *= 2;
            binary /= 10;
        }

        System.out.println("Decimal = " + decimal);
    }
}
