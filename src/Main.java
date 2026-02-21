//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("\n" +"Задача 1");
        for (int i = 1; i <=10; i++) {
            System.out.println(i);
        }

        System.out.println("\n" +"Задача 2");
        for (int q = 10; q <=10 && q > 0; q -= 1) {
            System.out.println(q);
        }

        System.out.println("\n" +"Задача 3");
        for (int w = 0; w <=17; w += 2) {
            System.out.println(w);
        }

        System.out.println("\n" +"Задача 4");
        for (int e = 10; e <=10 && e >= -10; e--) {
            System.out.println(e);
        }

        System.out.println("\n" +"Задача 5");
        for (int year = 1904; year <= 2096; year += 4) {
            System.out.println(year + " год является високосным");
        }

        System.out.println("\n" +"Задача 6");
        for (int r = 7; r <= 98; r += 7) {
            System.out.println(r);
        }

        System.out.println("\n" +"Задача 7");
        for (int t = 1; t <= 512; t *= 2) {
            System.out.println(t);
        }

        System.out.println("\n" +"Задача 8");
        int savings = 29000;
        int totalSavings = 0;
        for (int s = 1; s <= 12; s++) {
            totalSavings = totalSavings + savings;
            System.out.println("Месяц " + s +
                    " сумма накоплений равна " + totalSavings + " рублей");
        }

        System.out.println("\n" +"Задача 9");
        savings = 29000;
        totalSavings = 0;
        for (int s = 1; s <= 12; s++) {
            totalSavings = totalSavings + savings;
            totalSavings = totalSavings + totalSavings / 100;
            System.out.println("Месяц " + s +
                    " сумма накоплений равна " + totalSavings + " рублей");
        }

        System.out.println("\n" +"Задача 10");
        int num = 2;
        int result;
        for (int i = 1; i <= 10; i++) {
            result = num * i;
            System.out.println(num + "*" + i + "=" + result);
        }

    }
}