package of.of5_1.lf;

public class Dog implements Animal{

    private String name;
    private int age;

    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getAge() {
        return this.age;
    }

    @Override
    public String makeSound() {
        return this.name + " sier voff!";
    }

    @Override
    public String toString() {
        return "Dog [name=" + name + ", age=" + age + "]";
    }

    @Override
    public int compareTo(Animal o) {
        return this.age - o.getAge();
    }
    
}
