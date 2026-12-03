import java.util.Scanner;

public class octalnum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a decimal");
        Integer n = sc.nextInt();
        String cc = Integer.toOctalString(n);
        System.out.println("The octal number is:"+cc);
        sc.close(); 
    }
    
}
