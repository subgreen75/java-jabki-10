import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class MainTest {
    @Test
    void safeDivideTest() {
        System.out.println("Задание 1. Безопасное деление");
        Assertions.assertEquals(2, Main.safeDivide(4, 2));
        Assertions.assertThrows(ArithmeticException.class, () -> {
            Main.safeDivide(1, 0);
        });
        Assertions.assertEquals(2, Main.safeDivide(4, 0));
    }

    @Test
    void checkStrTest() {
        System.out.println("Задание 2. Проверка строки");
        Main.checkStr("   ");
    }

    @Test
    void decodeStrListTest() {
        System.out.println("Задание 3. Преобразование строки в число");
        List<String> strList = new ArrayList<>(List.of("10", "abc", "5"));
        List<Integer> numList = new ArrayList<>(Main.getNumList(strList));
        System.out.printf("Исходный массив: %s, Результат: %s\n", strList, numList);
    }
}