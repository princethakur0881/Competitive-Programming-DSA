import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            int x = scanner.nextInt();
        //   int going  = x;
        //   int returning = x;
        //   //5 days in a week 
        //   int answer = 5*(going+returning);
        //   System.out.println(answer);
            //when u are a professional how to slove it like this. u also know incomming and outing going are equal than u also consider at same 
            // u also know how many days in a week;
            System.out.println(5*(2*x));
        }
    }
}
