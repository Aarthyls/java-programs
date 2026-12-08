
public class LargestInArray {
    public static void main(String[] args) {
        int[] arr = {10, 50, 20, 80, 30};

        int largest = arr[0];

        for (int num : arr) {
            if (num > largest) {
                largest = num;
            }
        }

        System.out.println("Largest = " + largest);
    }
}
