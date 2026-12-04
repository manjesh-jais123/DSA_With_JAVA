import java.util.Scanner;
class Algebra {
    int add(int a, int b) {
        int ans = a + b;
        return ans;
    }
}

public class main {
    public static void main(String[] args) {
        Algebra obj = new Algebra();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int result = obj.add(a, b);

        System.out.println("The sum is: " + result);

        sc.close();
    }
}