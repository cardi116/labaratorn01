package lr1;
import java.util.Scanner;
import java.time.Year;
public class Example12 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите ващ возраст: ");
        int age = in.nextInt();
        int currentYear = Year.now().getValue();
        int birthYear = currentYear - age;
        System.out.println("Вы родились в : " + birthYear);
    }
}
