package soap.repository;

import soap.model.Person;
import soap.exception.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PersonRepositoryImpl implements PersonRepository {
    private final List<Person> personList;

    public PersonRepositoryImpl() {
        personList = new ArrayList<>();
        personList.add(new Person(1, "Alicja", 9, "Wroclaw"));
        personList.add(new Person(2, "Andrzej", 10, "Warszawa"));
        personList.add(new Person(3, "Bartek", 15, "Krakow"));
        personList.add(new Person(4, "Balbina", 20, "Wroclaw"));
    }

    @Override
    public List<Person> getAllPersons() { return personList; }

    @Override
    public Person getPerson(int id) throws PersonNotFoundException {
        for (Person p : personList) {
            if (p.getId() == id) return p;
        }
        throw new PersonNotFoundException();
    }

    @Override
    public Person addPerson(int id, String name, int age, String city) throws PersonExistsException, InvalidAgeException, InvalidNameException {
        if (age < 0) throw new InvalidAgeException();
        if (name == null || name.isEmpty()) throw new InvalidNameException();
        for (Person p : personList) {
            if (p.getId() == id) throw new PersonExistsException();
        }
        Person newPerson = new Person(id, name, age, city);
        personList.add(newPerson);
        return newPerson;
    }

    @Override
    public boolean deletePerson(int id) throws PersonNotFoundException {
        for (Person p : personList) {
            if (p.getId() == id) {
                personList.remove(p);
                return true;
            }
        }
        throw new PersonNotFoundException();
    }

    @Override
    public int countPersons() { return personList.size(); }

    @Override
    public List<Person> getPersonsAboveAge(int age) {
        return personList.stream().filter(p -> p.getAge() > age).collect(Collectors.toList());
    }

    @Override
    public List<Person> getPersonsFrom(String city) {
        return personList.stream().filter(p -> p.getCity().equalsIgnoreCase(city)).collect(Collectors.toList());
    }

    @Override
    public List<Person> getPersonsByFirstLetter(String letter) {
        return personList.stream()
                .filter(p -> p.getFirstName().toLowerCase().startsWith(letter.toLowerCase()))
                .collect(Collectors.toList());
    }
}