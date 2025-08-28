package exceptions;

public class InvalidTransferAmountException extends Exception {
    public InvalidTransferAmountException(Double amount) {
        super("Некорректная сумма перевода: " + amount);
    }
}
