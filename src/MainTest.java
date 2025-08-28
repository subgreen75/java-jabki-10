import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class MainTest {
    @Test
    void safeDivideTest() {
        System.out.println("Задание 1. Безопасное деление");
        Assertions.assertEquals(2, Main.safeDivide(4, 2));

        Assertions.assertEquals(null, Main.safeDivide(4, 0));
    }

    @Test
    void checkStrTest() {
        System.out.println("Задание 2. Проверка строки");
        Assertions.assertThrows(IllegalArgumentException.class, () -> {Main.checkStr("");});
        Assertions.assertThrows(IllegalArgumentException.class, () -> {Main.checkStr("   ");});
        Assertions.assertThrows(IllegalArgumentException.class, () -> {Main.checkStr(null);});
        Main.checkStr("строка");
    }

    @Test
    void decodeStrListTest() {
        System.out.println("Задание 3. Преобразование строки в число");
        List<String> strList = new ArrayList<>(List.of("10", "abc", "5"));
        List<Integer> numList = new ArrayList<>(Main.getNumList(strList));
        List<Integer> numListCorrect = new ArrayList<>(List.of(10, 5));
        Assertions.assertEquals(numList, numListCorrect);
    }
}