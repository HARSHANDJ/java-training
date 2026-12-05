import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long first = input.nextLong();
        long second = input.nextLong();
        System.out.println("Greatest: " + Math.max(first, second));
    }
}
