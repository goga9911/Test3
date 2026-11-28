import java.util.Scanner;

public class Lab3_Tedeluri_KB21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть ціле число: ");
        int number = scanner.nextInt();

        System.out.print("Введіть дробове число: ");
        double realNumber = scanner.nextDouble();

        scanner.nextLine();

        System.out.print("Введіть рядок: ");
        String text = scanner.nextLine();

        System.out.print("Введіть логічне значення: ");
        boolean logicalValue = scanner.nextBoolean();

        System.out.print("\n1. " + number + " " + realNumber + " " + text + " " + logicalValue + "\n");

        System.out.println("2. Число: " + number + ", дробове: " + realNumber + ", рядок: " + text + ", логічне: " + logicalValue);

        System.out.printf("3. %d %.2f %s %b%n", number, realNumber, text, logicalValue);

        System.out.printf("4. Десяткове: %d, дробове: %.3f, рядок: %s, логічне: %b%n", number, realNumber, text, logicalValue);

        System.out.printf("5. Шістнадцяткове: %x, дробове: %.1f, рядок: %s, логічне: %b%n", number, realNumber, text, logicalValue);

        System.out.printf("6. Вісімкове: %o, дробове: %.4f, рядок: %s, логічне: %b%n", number, realNumber, text, logicalValue);

        System.out.printf("7. Ціле: %5d, дробове: %10.2f, рядок: %10s, логічне: %b%n", number, realNumber, text, logicalValue);

        System.out.printf("8. Ціле: %05d, дробове: %.5f, рядок: %.5s, логічне: %B%n", number, realNumber, text, logicalValue);

        String result9 = String.format("9. %d | %.2f | %s | %b", number, realNumber, text, logicalValue);
        System.out.println(result9);

        String result10 = String.format("10. HEX: %x | дробове: %.3f | рядок: %s | логічне: %B", number, realNumber, text, logicalValue);
        System.out.println(result10);

        scanner.close();
    }
}