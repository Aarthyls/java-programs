import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Arun");
        names.add("Priya");
        names.add("Kumar");

        System.out.println(names);

        names.remove("Priya");

        System.out.println(names);
    }
}
