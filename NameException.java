package Oct6;

public class NameException extends Exception {
    public NameException(String name) {
        super("Invalid name: " + name);
    }
}
