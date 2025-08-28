package exceptions;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(String item) {
        super("код (" + item + ") не найден в карте товаров");
    }
}
