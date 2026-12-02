package soap.model;

public class Person {
    private int id;
    private String firstName;
    private int age;
    private String city;

    public Person() {
    }

    public Person(int id, String firstName, int age, String city) {
        this.id = id;
        this.firstName = firstName;
        this.age = age;
        this.city = city;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}