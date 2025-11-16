package lr1;
import java.util.Scanner;
import java.time.Year;
public class Example11 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите имя: ");
        String name = in.nextLine();

        System.out.print("Введите год рождения: ");
        int birthYear = in.nextInt();
        int currentYear = Year.now().getValue();
        int age = currentYear - birthYear;
        System.out.println("Имя " + name +" Возраст " + age);
    }
}
