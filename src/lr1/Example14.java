package lr1;
import java.util.Scanner;
public class Example14 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите число: ");
        int num = in.nextInt();
        int first = num - 1;
        int current = num;
        int second = num + 1;

        int sum = first +   current + second;
        int third = sum * sum;
        System.out.println("Последовательность:");
        System.out.println("1: " + first);
        System.out.println("2: " + current);
        System.out.println("3: " + second);
        System.out.println("4: " + third + " (квадрат суммы первых трех)");

        in.close();
    }
}
