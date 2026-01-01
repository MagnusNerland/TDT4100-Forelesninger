package of.of0.kode;

public class Eksempel {

    public int x;
    public String y;

    public Eksempel(int x, String y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "Eksempel{" +
                "x=" + x +
                ", y='" + y + '\'' +
                '}';
    }

    public static void main(String[] args) {
        Eksempel e = new Eksempel(1, "hei");
        System.out.println(e);
    }
}