package NumberSystem;
import java.util.Scanner;
public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int biary_num = sc.nextInt();
        int ans = 0;
        int pw = 1;

        while (biary_num > 0) {
            int unit_digit = biary_num % 10;
            ans = ans + (unit_digit * pw);
            biary_num /= 10;
            pw *= 2;
        }
        System.out.println(ans);
    }
}
