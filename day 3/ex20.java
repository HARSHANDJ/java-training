import java.util.Scanner;

public class ex20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char character = input.next().charAt(0);
        int asciiValue = character;
        System.out.println("ASCII value: " + asciiValue);
        System.out.println(asciiValue % 2 == 0 ? "Even" : "Odd");
    }
}
