package lr1;
import java.util.Scanner;
public class Example15 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите первое число: ");
        double num = in.nextDouble();
        System.out.print("Введите второе число: ");
        double num2 = in.nextDouble();
        double sum = num + num2;
        double sub = num - num2;
        System.out.println("Сумма: " + sum);
        System.out.println("Разность: " + sub);

        in.close();
    }
}
