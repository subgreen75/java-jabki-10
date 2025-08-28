import exceptions.InsufficientBalanceException;
import exceptions.InvalidRatingException;
import exceptions.InvalidTransferAmountException;
import exceptions.ItemNotFoundException;
import exceptions.LoginFailedException;
import exceptions.NegativeDepositException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    // список товаров (для задания 6)
    static HashMap<String, String> items = new HashMap<>();

    // список пользователей\паролей для задания 8
    static HashMap<String, String> users = new HashMap<>();

    // список счетов (для задания 9)
    static HashMap<String, Double> accounts = new HashMap<>();

    // список товаров (для задания 10)
    static HashMap<String, Integer> products = new HashMap<>();

    public static void main(String[] args) {
        // Задания 1-3 тестировал в MainTest

        /**
         * Задание 4. Простая валидация возраста
         *
         * Метод setAge(int age) должен выбрасывать IllegalArgumentException, если возраст меньше нуля. Обработайте исключение и выведите сообщение
         */
        System.out.println("Задание 4. Простая валидация возраста");
        try {
            setAge(10);
            setAge(20);
            setAge(0);
            setAge(-1);
        } catch (IllegalArgumentException e) {
            System.out.printf("Ошибка валидации возраста. Текст ошибки = %s\n", e.getMessage());
        }

        /**
         * Задание 5. Собственное исключение: депозит
         *
         * Создайте исключение NegativeDepositException, и метод deposit(double amount), который выбрасывает это исключение при отрицательном значении.
         * Обработайте его в main
         */
        System.out.println("Задание 5. Собственное исключение: депозит");
        try {
            deposit(100);
            deposit(-100);
        } catch (NegativeDepositException e) {
            System.out.printf("Ошибка = %s\n", e.getMessage());
        }

        /**
         * Задание 6. Поиск товара по коду
         *
         * Реализуйте метод getItem(String code).
         * Если код не найден в карте товаров, выбросите ItemNotFoundException, унаследованное от RuntimeException.
         * Продемонстрируйте поведение в main.
         */
        System.out.println("Задание 6. Поиск товара по коду");
        // добавим элементы в мап items
        items.put("01", "Телевизор");
        items.put("02", "Холодильник");
        items.put("03", "Микроволновка");
        System.out.printf("Исходный список %s\n", items);
        try {
            System.out.printf("Товар по коду %s = %s\n", "01", getItem("01"));
            System.out.printf("Товар по коду %s = %s\n", "02", getItem("02"));
            System.out.printf("Товар по коду %s = %s\n", "04", getItem("04"));
        } catch (ItemNotFoundException e) {
            System.out.printf("Ошибка = %s\n", e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.printf("%s\n", e.getMessage());
        }

        /**
         * Задание 7. Чтение из файла
         *
         * Реализуйте метод readFile(String path), который читает текстовый файл
         * и возвращает список строк. Используйте BufferedReader, перехватите IOException, выведите сообщение об ошибке
         */
        System.out.println("Задание 7. Чтение из файла");
        List<String> list = new ArrayList<>();
        list = readFile("c:/temp/test.txt");
        if (!list.isEmpty()) {
            System.out.println("Содержимое файла: ");
            list.forEach(System.out::println);
        }

        /**
         * Задание 8. Система логина
         *
         * Создайте метод login(String username, String password), в котором логин и пароль проверяются на корректность.
         * Если один из них не совпадает — выбрасывается LoginFailedException. Исключение должно наследоваться от Exception.
         */
        System.out.println("Задание 8. Система логина");
        // заполним первоначально список логинов, паролей
        users.put("ivanov_ss", "12345");
        users.put("petrov_ir", "56789");
        users.put("sidorov_pn", "7890");
        try {
            login("ivanov_ss", "12345");
            login("ivanov_ss", "123456");
        } catch (LoginFailedException e) {
            System.out.printf("Ошибка = %s\n", e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.printf("Ошибка = %s\n", e.getMessage());
        }

        /**
         * Задание 9. Банковский перевод с валидацией
         *
         * Метод transfer(fromAccount, toAccount, amount):
         *
         * выбрасывает InvalidTransferAmountException, если сумма <= 0
         * выбрасывает InsufficientBalanceException, если баланс отправителя меньше суммы
         * содержит try-catch в main
         */
        System.out.println("Задание 9. Банковский перевод с валидацией");
        // заполним первоначально счета с суммами депозитов
        accounts.put("ABC12345", 100.00);
        accounts.put("QWE12345", 200.50);
        accounts.put("ASD12345", 300.75);
        System.out.printf("Список счетов %s\n", accounts);
        try {
            transfer("ABC12345", "QWE12345", 50.0);
            System.out.printf("Список счетов %s\n", accounts);
            transfer("ABC12345", "QWE12345", 150.0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        } catch (InvalidTransferAmountException e) {
            System.out.println(e.getMessage());
        }

        /**
         * Задание 10. Сервис оценки товара
         *
         * Реализуйте метод rateProduct(int rating), который:
         *
         * принимает значение от 1 до 5
         * выбрасывает InvalidRatingException (checked), если значение вне диапазона
         * сохраняет рейтинг в списке, если всё хорошо
         * также перехватывает NumberFormatException, если рейтинг пришёл в виде строки, но содержит нечисловое значение
         */
        System.out.println("Задание 10. Сервис оценки товара");
        // заполним первоначально список
        products.put("Молоток", 0);
        products.put("Отвертка", 0);
        System.out.printf("Список товаров %s\n", products);
        // заполним рейтинг
        rateProduct("5", "Молоток");
        rateProduct("6", "Отвертка");
        rateProduct("3", "Пила");
        rateProduct("S", "Пила");
        System.out.printf("Список товаров %s\n", products);
    }

    /**
     * Метод Безопасное деление
     *
     * @param a первое число
     * @param b первое число
     * @return результат (double) деления a на b
     */
    public static Double safeDivide(int a, int b) {
        try {
            if (b == 0) {
                throw new ArithmeticException("Деление на ноль запрещено");
            }
            return (double) a / (double) b;
        }
        catch (ArithmeticException e) {
            System.out.println("Деление на ноль запрещено");
            return null;
        }
    }

    /**
     * метод, который принимает строку и выбрасывает IllegalArgumentException, если строка пуста или состоит только из пробелов
     *
     * @param str - строка
     */
    public static void checkStr(String str) {
        if (str == null || str.trim().length() == 0) {
            throw new IllegalArgumentException("Строка пуста или состоит только из пробелов");
        }
    }

    /**
     * 3. Преобразование строки в число
     * <p>
     * Метод преобразует список строк list в список целых чисел с обработкой ошибки
     *
     * @param list список строк
     * @return список целых чисел
     */
    public static List<Integer> getNumList(List<String> list) {
        List<Integer> numList = new ArrayList<>();
        String s = "";
        for (int i = 0; i < list.size(); i++) {
            try {
                s = list.get(i);
                numList.add(Integer.decode(s));
            } catch (NumberFormatException e) {
                //логируем ошибку
                System.out.printf("При добавлении элемента списка %s произошла ошибка %s. Элемент не добавлен\n", s, e.getMessage());
            }
        }
        System.out.printf("Количество добавленных элементов = %s\n", numList.size());
        return numList;
    }

    /**
     * Метод добавления значения возраста
     *
     * @param age - возраст, лет
     */
    public static void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст (" + age + ") не должен быть отрицательным");
        }
        System.out.printf("Установлен возраст = %d\n", age);
    }

    /**
     * Метод - кладем на депозит
     *
     * @param amount - сумма на депозит
     */
    public static void deposit(double amount) throws NegativeDepositException {

        if (amount < 0) {
            throw new NegativeDepositException(amount);
        }
        System.out.printf("На депозит положили сумму %.2f\n", amount);
    }

    /**
     * Метод возвращает название эелемента мапа по коду
     *
     * @param code - код товара
     * @return - наименование товара
     */
    public static String getItem(String code) {
        if (code == null || code.trim().length() == 0) {
            throw new IllegalArgumentException("Введите код");
        }
        if (items.containsKey(code)) {
            return items.get(code);
        } else {
            throw new ItemNotFoundException(code);
        }
    }

    /**
     * Читает файл из path и возвращает список строк содержимого
     *
     * @param path - полный путь и имя файла
     * @return - список строк содержимого
     */
    public static List<String> readFile(String path) {
        System.out.printf("Имя файла = %s\n", path);
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            return reader.lines().collect(Collectors.toList());
        } catch (IOException e) {
            System.err.printf("Ошибка чтения файла: %s\n", e.getMessage());
            return Collections.emptyList();
        }
    }

    /**
     * Проверяет корректность имя пользователоя и пароля
     *
     * @param username - имя пользователя
     * @param password - пароль
     */
    public static void login(String username, String password) throws LoginFailedException {
        if (username == null || username.trim().length() == 0) {
            throw new IllegalArgumentException("Введите значение Имя пользователя");
        }
        if (password == null || password.trim().length() == 0) {
            throw new IllegalArgumentException("Введите значение Пароль");
        }
        if (!users.containsKey(username) || !users.get(username).equals(password)) {
            throw new LoginFailedException();
        }
        System.out.println("Данные корректны");
    }

    /**
     * Переводит сумму amount со счета fromAccount на счет toAccount
     *
     * @param fromAccount -- номер счета-источник
     * @param toAccount   -- номер счета-приемник
     * @param amount      -- сумма перевода
     */
    public static void transfer(String fromAccount, String toAccount, Double amount) throws InvalidTransferAmountException, InsufficientBalanceException {
        if (fromAccount == null || toAccount == null || amount == null) {
            throw new IllegalArgumentException("Некорретные значения fromAccount, toAccount, amount");
        }
        if (amount < 0) {
            throw new InvalidTransferAmountException(amount);
        }
        if (accounts.containsKey(fromAccount) && accounts.containsKey(toAccount) && accounts.get(fromAccount) < amount) {
            throw new InsufficientBalanceException(fromAccount, amount);
        }
        accounts.put(fromAccount, accounts.get(fromAccount) - amount);
        accounts.put(toAccount, accounts.get(toAccount) + amount);
        System.out.printf("Осуществлен перевод со счета:%s на счет:%s, сумма:%s\n", fromAccount, toAccount, amount);
    }

    public static void rateProduct(String rating, String product) {
        int rate;
        try {
            rate = Integer.parseInt(rating);
            if (rate < 1 || rate > 5) {
                throw new InvalidRatingException(rate);
            }
            products.put(product, rate);
            System.out.printf("Для продукта %s установлен рейтинг %s.\n", product, rate);
        } catch (NumberFormatException e) {
            System.out.printf("Значение рейтинга для товара %s не числовое %s\n", product, rating);
        } catch (InvalidRatingException e) {
            System.out.printf("При сохранении рейтинга для товара %s произошла ошибка %s\n", product, e.getMessage());
        }
    }
}