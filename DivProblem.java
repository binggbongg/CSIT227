package Oct6;

import java.util.Scanner;

public class DivProblem {
    public static void main(String[] args) {
        int a, b;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of a: ");
        a = sc.nextInt();
        System.out.print("Enter the value of b: ");
        b = sc.nextInt();
        try {
            System.out.println("Quotient is " + a/b);
        } catch(Throwable e){
            System.out.println("Invalid division");
        }
    }
}
