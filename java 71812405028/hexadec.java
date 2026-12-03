import java.util.Scanner;
public class hexadec {  
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a decimal");
        Integer n = sc.nextInt();
        String cc = Integer.toHexString(n);
        System.out.println("The hexadecimal number is:"+cc);
        sc.close(); 
    }    
}
