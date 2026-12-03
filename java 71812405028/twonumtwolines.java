import java.util.Scanner;

public class twonumtwolines {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers with space between them");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("The first number is:"+a);
        System.out.println("The second number is:"+b);
        
        sc.close();
}}
