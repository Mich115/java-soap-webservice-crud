package soap.exception;

import jakarta.xml.ws.WebFault;

@WebFault
public class PersonExistsException extends Exception {
    public PersonExistsException() {
        super("Ta osoba już istnieje");
    }

    public PersonExistsException(String message) {
        super(message);
    }
}