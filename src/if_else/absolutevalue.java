package if_else;

import java.util.Scanner;

public class absolutevalue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int num = sc.nextInt();
        if(num>=0){
            System.out.println(num);
        }
        else{
            System.out.println(-num);
        }
    }
}
