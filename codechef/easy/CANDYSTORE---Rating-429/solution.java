import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
    if(x<y){
        int totalExtra = y-x;
        int totalExtraRupee = totalExtra*2;
        int answer = x+totalExtraRupee;
        System.out.println(answer);
    }
    else{
        System.out.println(y);
    }
        }
    }
}
