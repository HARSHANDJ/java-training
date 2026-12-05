import java.util.*;
public class thirtythree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        int lastDigit = Math.abs(n % 10);
        
        System.out.println("Last digit: " + lastDigit);
        
        scanner.close();
    
}}
