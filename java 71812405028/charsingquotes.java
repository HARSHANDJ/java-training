import java.util.Scanner;

public class charsingquotes {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character");
        char n = sc.next().charAt(0);
        System.out.println("The character is:" + "'" + n + "'");
    sc.close();
}
}