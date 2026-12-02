package soap.exception;

import jakarta.xml.ws.WebFault;

@WebFault
public class InvalidAgeException extends Exception {
    public InvalidAgeException() {
        super("Wiek nie moze byc ujemny");
    }
    public InvalidAgeException(String message) {
        super(message);
    }
}