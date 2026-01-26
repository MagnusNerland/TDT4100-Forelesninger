package of.of2.lf;

public class GolfBall {
    private double diameter = 42.67;
    private String color = "white";

    GolfBall() {
    }

    GolfBall(String color) {
        this.color = color;
    }

    GolfBall(double diameter, String color) {
        this.diameter = diameter;
        this.color = color;
    }

    @Override
    public String toString() {
        return "GolfBall [diameter=" + diameter + ", color=" + color + "]";
    }

    public static void main(String[] args) {
        GolfBall ball = new GolfBall(100.0, "blue");
        GolfBall b2 = new GolfBall();
        GolfBall b3 = new GolfBall("yellow");
        System.out.println(ball);
        System.out.println(b2);
        System.out.println(b3);
    }
}
