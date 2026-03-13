package of.of7.lf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Boss extends Employee{

    private Collection<Employee> subordinates = new ArrayList<>();

    public Boss(String name, Collection<Employee> subordinates) {
        super(name, "Boss");
        if (subordinates.isEmpty()) {
            throw new IllegalArgumentException("Subordinates list is empty!");
        }
        this.subordinates = subordinates;
    }

    @Override
    public boolean canPerformTask(String task) {
        return this.subordinates.stream().anyMatch(sub -> sub.canPerformTask(task));
    }

    @Override
    public void performTask(String task) {
        this.subordinates.stream()
            .filter(sub -> sub.canPerformTask(task))
            .findAny()
            .orElseThrow(() -> new IllegalStateException("Boss has no subordinates that can perform task!"))
            .performTask(task);
    }

    public static void main(String[] args) {
        Assistant assistant = new Assistant("Mathea");
        Consultant temp = new Consultant("Trine", "IT", 1);

        Boss boss = new Boss("Børge", List.of(assistant, temp));

        boss.performTask("Arrange meeting");
        boss.performTask("order stock");
        boss.performTask("pay salaries");
    }
    
}
