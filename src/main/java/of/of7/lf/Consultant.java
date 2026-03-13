package of.of7.lf;

public class Consultant extends Employee {

    private int numberOfRemainingTasks;

    public Consultant(String name, String role, int numberOfRemainingTasks) {
        super(name, role);
        this.numberOfRemainingTasks = numberOfRemainingTasks;
    }

    @Override
    public boolean canPerformTask(String task) {
        return this.numberOfRemainingTasks > 0;
    }

    @Override
    public void performTask(String task) {
        super.performTask(task);
        this.numberOfRemainingTasks--;
    }
    
}
