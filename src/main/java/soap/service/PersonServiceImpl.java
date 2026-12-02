package soap.service;

import soap.model.Person;
import soap.repository.PersonRepository;
import soap.repository.PersonRepositoryImpl;
import soap.exception.*;
import jakarta.jws.WebService;
import java.util.List;

@WebService(endpointInterface = "soap.service.PersonService")
public class PersonServiceImpl implements PersonService {
    private final PersonRepository repository = new PersonRepositoryImpl();

    @Override public List<Person> getAllPersons() { return repository.getAllPersons(); }
    @Override public Person getPerson(int id) throws PersonNotFoundException { return repository.getPerson(id); }
    @Override public Person addPerson(int id, String name, int age, String city) throws PersonExistsException, InvalidAgeException, InvalidNameException {
        return repository.addPerson(id, name, age, city);
    }
    @Override public boolean deletePerson(int id) throws PersonNotFoundException { return repository.deletePerson(id); }
    @Override public int countPersons() { return repository.countPersons(); }
    @Override public List<Person> getPersonsAboveAge(int age) { return repository.getPersonsAboveAge(age); }
    @Override public List<Person> getPersonsFrom(String city) { return repository.getPersonsFrom(city); }
    @Override public List<Person> getPersonsByFirstLetter(String letter) { return repository.getPersonsByFirstLetter(letter); }
}