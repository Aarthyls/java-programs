
public class SmallestInArray {
    public static void main(String[] args) {
        int[] arr = {10, 50, 20, 80, 30};

        int smallest = arr[0];

        for (int num : arr) {
            if (num < smallest) {
                smallest = num;
            }
        }

        System.out.println("Smallest = " + smallest);
    }
}
