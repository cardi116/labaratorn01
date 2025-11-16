package lr1;
import java.util.Scanner;
public class Example13 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        int num = in.nextInt();

        System.out.print("Введите второе число ");
        int num2 = in.nextInt();

        int sum = num + num2;
        System.out.println("Сумма: " + sum);
            in.close();
    }
}
