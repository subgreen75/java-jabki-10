package exceptions;

public class LoginFailedException extends Exception {
    public LoginFailedException() {
        super("Некорректное имя или пароль");
    }
}
