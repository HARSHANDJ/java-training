import java.util.Scanner;

public class ex19 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long first = input.nextLong();
        long second = input.nextLong();
        if (first == 0 || second == 0) {
            System.out.println("Product is zero");
        } else if ((first < 0) == (second < 0)) {
            System.out.println("Product is positive");
        } else {
            System.out.println("Product is negative");
        }
    }
}
