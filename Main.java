package Oct6;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age;
        String name, lastname;
        while (true){

            try {
                System.out.print("Enter name: ");
                name = sc.nextLine();
                int dot = name.lastIndexOf('.'); // valid name has M.I. (Ex.: Jay Vince D. Serato)
                if(dot == -1){
                    throw new NameException(name); // custom exception error if no M.I.
                }

                lastname = name.substring(dot+2);
                System.out.print("Enter age: ");
                age = sc.nextInt();

                if(age < 0){
                    throw new InputMismatchException();
                }

                break;
            } catch(InputMismatchException e) { // happens when you enter a string in the enter age part
                System.out.println("Entered age is not valid.");
                sc.nextLine();
            } catch(StringIndexOutOfBoundsException | NameException e) {
                System.out.println("Entered name is not valid.");
            }
           }
        System.out.println(lastname + ", your age is " + age + ".");
    }
}
