package exceptions;

public class InvalidRatingException extends Exception {
    public InvalidRatingException(int rating) {
        super("Некорректное значение рейтинга: " + rating + " (должно быть от 1 до 5)");
    }
}
