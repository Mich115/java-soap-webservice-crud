package soap.exception;

import jakarta.xml.ws.WebFault;

@WebFault
public class InvalidNameException extends Exception {
    public InvalidNameException() {
        super("Imie nie moze byc puste");
    }
    public InvalidNameException(String message) {
        super(message);
    }
}