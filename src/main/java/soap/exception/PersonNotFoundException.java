package soap.exception;

import jakarta.xml.ws.WebFault;

@WebFault
public class PersonNotFoundException extends Exception {
    public PersonNotFoundException() {
        super("Ta osoba nie istnieje");
    }

    public PersonNotFoundException(String message) {
        super(message);
    }
}