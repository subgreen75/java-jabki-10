package exceptions;

public class NegativeDepositException extends Exception {
    public NegativeDepositException(Double amount) {
        super("Попытка занести на депозит отрицательное значение (" + amount + ")");
    }
}
