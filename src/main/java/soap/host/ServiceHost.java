package soap.host;

import soap.service.PersonServiceImpl;
import jakarta.xml.ws.Endpoint;
import java.io.IOException;

public class ServiceHost {
    public static void main(String[] args) {
        System.out.println("Web Service PersonService is running...");

        PersonServiceImpl psi = new PersonServiceImpl();

        Endpoint.publish("http://localhost:8081/personservice", psi);

        System.out.println("Press ENTER to STOP ");

        try {
            System.in.read();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.exit(0);
    }
}