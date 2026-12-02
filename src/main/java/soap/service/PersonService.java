package soap.service;

import soap.model.Person;
import soap.exception.*;
import jakarta.jws.WebService;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import java.util.List;

@WebService
public interface PersonService {
    @WebMethod List<Person> getAllPersons();
    @WebMethod Person getPerson(@WebParam(name="id") int id) throws PersonNotFoundException;
    @WebMethod Person addPerson(
            @WebParam(name="id") int id,
            @WebParam(name="name") String name,
            @WebParam(name="age") int age,
            @WebParam(name="city") String city
    ) throws PersonExistsException, InvalidAgeException, InvalidNameException;
    @WebMethod boolean deletePerson(@WebParam(name="id") int id) throws PersonNotFoundException;
    @WebMethod int countPersons();
    @WebMethod List<Person> getPersonsAboveAge(@WebParam(name="age") int age);
    @WebMethod List<Person> getPersonsFrom(@WebParam(name="city") String city);
    @WebMethod List<Person> getPersonsByFirstLetter(@WebParam(name="letter") String letter);
}