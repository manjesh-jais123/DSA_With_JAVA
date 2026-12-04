import java.util.Scanner;
public class divisibleby5butnot3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if(n%5==0 & n%3!=0){
            System.out.println("Divisible by 5 but not divisible by 3");
        }
        else{
            System.out.println("Divisible by 3 but divisible by 5");
        }
    }
}
