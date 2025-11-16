package lr1;
import java.util.Scanner;
public class Example6 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Input last name: ");
        String lastName = in.nextLine();

        System.out.println("Input first name: ");
        String firstname = in.nextLine();

        System.out.println("Input middle name: ");
        String middleName = in.nextLine();

        System.out.println("Hi " + lastName + "," + firstname + "," + middleName);
    }
}
