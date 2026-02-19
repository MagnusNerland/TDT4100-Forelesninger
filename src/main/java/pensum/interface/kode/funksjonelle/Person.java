/**
 * En enkel Person-klasse for å demonstrere bruk av funksjonelle grensesnitt
 * og streams.
 */
public class Person {
    private String name;
    private int age;
    private char gender;

    public Person(String name, int age, char gender) {
        setName(name);
        setAge(age);
        setGender(gender);
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }

    public void setAge(int age) { this.age = age; }

    public char getGender() { return gender; }

    public void setGender(char gender) { this.gender = gender; }

    @Override
    public String toString() { return name + " " + age + " " + gender; }
}
