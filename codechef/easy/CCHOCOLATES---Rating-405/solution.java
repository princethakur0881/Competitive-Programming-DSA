import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            int z = scanner.nextInt();
           int totalFive = x*5;
           int totalTen = y*10;
           int maxChoco = (totalTen+totalFive)/z;
           System.out.println(maxChoco);
        }
    }
}
