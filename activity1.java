
import java.util.Scanner;

public class activity1 {
    public static void main(String[] args) {
        System.out.println("print the number in descending order");
        for(int i=10; i>=1; i--) {
            System.out.println(i);
        }

        System.err.println("print the number in ascending order");

        int j=1;
        while(j<=10) {
            System.out.println(j);
            j++;
        }

        System.err.println("how to take a input from user");
        Scanner sc = new Scanner(System.in);
        System.out.println("(please enter a your name)");
        
        
        String name = sc.nextLine();
        System.err.println("hello "+name);
    }
}   