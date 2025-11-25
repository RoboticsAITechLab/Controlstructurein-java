
import java.util.Scanner;

public class activity2 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.println("enter the number of subject");
       int n = sc.nextInt();

       int marks[] = new int[n];

       System.out.println("enter the marks of each subject");
       for(int i=0; i<n; i++) {
           marks[i] = sc.nextInt();
       }

       int sum = 0;
       for (int j=0;j<n;j++) {
        sum=sum+marks[j];
       }
        int percentage = (sum/n);
        System.out.println("the percentage is "+percentage);

        if(percentage>=90) {
            System.out.println("grade A");
        }
        else if(percentage>=80) {
            System.out.println("grade B");
        }
        else if(percentage>=70) {
            System.out.println("grade C");
        }
        else if(percentage>=60) {
            System.out.println("grade D");
        }
        else {
            System.out.println("fail");
        }
    } 
}

