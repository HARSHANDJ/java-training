import java.util.Scanner;
public class asciitochar {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a ASCII NUMBER");
        int n = sc.nextInt();
        String c = Character.toString(n);
        System.out.println("The char of ascii value is :" +c);
        sc.close(); 
    
}}
