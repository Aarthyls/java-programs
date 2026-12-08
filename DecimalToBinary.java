
public class DecimalToBinary {
    public static void main(String[] args) {
        int number = 10;
        int original = number;
        String binary = "";

        while (number > 0) {
            int remainder = number % 2;
            binary = remainder + binary;
            number /= 2;
        }

        System.out.println("Binary of " + original + " = " + binary);
    }
}
