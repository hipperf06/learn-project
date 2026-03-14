
import java.util.Scanner;
import java.util.ArrayList;

public class goo{

public static void main(String[] args) {
    ArrayList<Integer> list = new ArrayList<>();
    list.add(1);
    list.add(2);
    System.out.println(list);
    try (Scanner sc = new Scanner(System.in)) {
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            System.out.println(n);
        } else {
            System.out.println("No input provided");
        }
    }
}
}
