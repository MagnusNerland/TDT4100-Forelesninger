package of.of6.kode;

public class Employee {
    private String name;
    private String role; //Junior, HR, Manager

    public Employee(String name, String role){
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return this.name;
    }

    public String getRole() {
        return this.role;
    }
}
