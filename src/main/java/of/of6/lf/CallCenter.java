package of.of6.lf;

import java.util.ArrayList;
import java.util.List;

public class CallCenter implements CallRecipient{
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        if (this.employees.contains(employee)) {
            throw new IllegalStateException("Employee " + employee + "already in the callcenter list" );
        }
        this.employees.add(employee);
    }

    private Employee getEmployeeForTask(String role) {
        return this.employees.stream()
            .filter(employee -> employee.getRole().equals(role))
            .min((e1,e2) -> e1.getNumberOfCalls() - e2.getNumberOfCalls())
            .get();
    }

    @Override
    public void answerCall(String call) {
        String role;
        if (call.equals("Klage")) {
            role = "Junior";
        }
        else if(call.equals("Internt")) {
            role = "HR";
        }
        else if(call.equals("Avansert")) {
            role = "Manager";
        }
        else {
            role = "Junior";
        }
        this.getEmployeeForTask(role).answerCall(call);
    }
}
