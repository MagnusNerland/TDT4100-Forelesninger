package of.of4.lf;

import java.util.ArrayList;
import java.util.List;

public class Department {

    private Department parent;
    private List<Department> subDepartments = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    public Department(){

    }

    public Department(Department parent) {
        if (parent == null) {
            throw new IllegalArgumentException("Kan ikke være null! Bruk annen konstruktør!");
        }
       this.parent = parent;
       this.parent.addSubDepartment(parent);
    }

    public Department getParent() {
        return this.parent;
    }

    private void addSubDepartment(Department subDepartment) {
        if (subDepartment == null) {
            throw new IllegalArgumentException("Kan ikke legge till null subdepartment!");
        }

        if (subDepartments.contains(subDepartment)) {
            throw new IllegalStateException("Allerede en subdepartment!");
        }
        subDepartments.add(subDepartment);
    }

    public boolean containsDep(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Kan ikke være null!");
        }

        if (subDepartments.contains(department)) {
            return true;
        }
        for (Department subDepartment : subDepartments) {
            if (subDepartment.subDepartments.contains(department)) {
                return true;
            }
        }
        return false;
    }

    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee kan ikke være null!");
        }
        if (employees.contains(employee)) {
            throw new IllegalStateException("Employee allerede ansatt!");
        }
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Kan ikke være null!");
        }
        if (!employees.contains(employee)) {
            throw new IllegalStateException("Er ikke ansatt!");
        }
        employees.remove(employee);
    }
}
