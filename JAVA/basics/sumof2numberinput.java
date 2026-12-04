import java.util.Scanner;
public class sumof2numberinput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number: ");
        int first = sc.nextInt();

        System.out.print("Enter Second number: ");
        int second = sc.nextInt();
        
        int sum = first + second;
        System.out.println("Sum is:" + sum);
        int sub = first - second;
        System.out.println("Sub is:" + sub);
        int mul = first * second;
        System.out.println("Mul is:" + mul);
        int div = first / second;
        System.out.println("Div is:" + div);
        int rem = first % second;
        System.out.println("Rem is:" + rem);
    }
}
