package soap.repository;

import soap.model.Person;
import soap.exception.*;
import java.util.List;

public interface PersonRepository {
    List<Person> getAllPersons();
    Person getPerson(int id) throws PersonNotFoundException;
    Person addPerson(int id, String name, int age, String city) throws PersonExistsException, InvalidAgeException, InvalidNameException;
    boolean deletePerson(int id) throws PersonNotFoundException;
    int countPersons();

    List<Person> getPersonsAboveAge(int age);
    List<Person> getPersonsFrom(String city);
    List<Person> getPersonsByFirstLetter(String letter);
}