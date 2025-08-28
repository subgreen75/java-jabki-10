package exceptions;

public class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String fromAccount, Double amount) {
        super("На счету " + fromAccount + " недостаточно средств для списания суммы " + amount);
    }
}
