import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // ----------- 1. Приветствие пользователя -----------
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите ваше имя: ");
        String user = scanner.nextLine();
        System.out.println("Привет, " + user + "!");

        /*
          Для целочисленных типов диапазон определяется количеством бит.
          Например, тип int занимает 32 бита. Один бит — знак, остальные 31 — значащие.
          Поэтому диапазон int = от -2^31 до 2^31 - 1.

          Для типов с плавающей точкой (float и double) диапазоны определяются форматом IEEE 754,
          где часть бит выделена под мантиссу, часть — под экспоненту. Поэтому диапазон огромный,
          но точность ограничена количеством бит мантиссы.
         */

        System.out.println("\nМаксимальные и минимальные значения типов данных:");
        System.out.println("byte:    (" + Byte.MIN_VALUE + ";" + Byte.MAX_VALUE + ")");
        System.out.println("short:   (" + Short.MIN_VALUE + ";" + Short.MAX_VALUE + ")");
        System.out.println("int:     (" + Integer.MIN_VALUE + ";" + Integer.MAX_VALUE + ")");
        System.out.println("long:    (" + Long.MIN_VALUE + ";" + Long.MAX_VALUE + ")");
        System.out.println("float:   (" + Float.MIN_VALUE + ";" + Float.MAX_VALUE + ")");
        System.out.println("double:  (" + Double.MIN_VALUE + ";" + Double.MAX_VALUE + ")");


        System.out.print("\nВведите длину ребра икосаэдра: ");
        double a = scanner.nextDouble();
        double volume = (5.0 * (3 + Math.sqrt(5)) / 12.0) * Math.pow(a, 3);

        System.out.println("Объём икосаэдра: " + volume);
    }
}
