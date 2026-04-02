import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Конвертер валют");

        System.out.println("Введите количество рублей:");
        double rubCount = new Scanner(System.in).nextDouble();

        System.out.println("Введите текущий курс евро:");
        double eurPrice = new Scanner(System.in).nextDouble();

        System.out.println("Введите текущий курс доллара:");
        double dolPrice = new Scanner(System.in).nextDouble();

        System.out.println(rubCount + "  рублей это" + rubCount * (1/eurPrice) + "евро");
        System.out.println(rubCount + "  рублей это" + rubCount * (1/dolPrice) + "долларов");
    }
}