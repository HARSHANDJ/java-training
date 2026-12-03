import java.util.Scanner;
public class ascivalue {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character");
       char c = sc.next().charAt(0);
       int n = (int)c;
       System.out.println("The ascii value of the char is :" +n);
        sc.close(); 
    }

}
