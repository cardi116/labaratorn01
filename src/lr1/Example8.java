package lr1;
import java.util.Scanner;
public class Example8 {
    static void main(String[] args) {
         Scanner in = new Scanner(System.in);

        System.out.print("Введите день недели: ");
        String dayofweek = in.nextLine();

        System.out.print("Введите месяц: ");
        String month = in.nextLine();

        System.out.print("Введите дату(числом): ");
        int date = in.nextInt();

        System.out.println("Сегодня: " + dayofweek + ", " + date + ", " + month);
    }
}
