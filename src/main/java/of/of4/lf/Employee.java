package of.of4.lf;

public class Employee {

    private Department department;

    public Employee(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Kan ikke ansettes i null!");
        }
        this.department = department;
        this.department.addEmployee(this);
    }

    public void promote() {
        if (this.department == null) {
            throw new IllegalStateException("Jobber ingen steder!");
        }
        if (this.department.getParent() == null) {
            throw new IllegalStateException("Jobber allerede øverst");
        }
        this.department.removeEmployee(this);
        this.department = this.department.getParent();
        this.department.addEmployee(this);
    }

    public void quit() {
        if (this.department == null) {
            throw new IllegalStateException("Jobber ingen steder!");
        }
        this.department.removeEmployee(this);
        this.department = null;
    }
}
