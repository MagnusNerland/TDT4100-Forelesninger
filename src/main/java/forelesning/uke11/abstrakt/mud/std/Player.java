package forelesning.uke11.abstrakt.mud.std;

public class Player extends Living {

    String name;

    public Player(String name) {
        super(10, 10);
        this.name = name;
    }

    @Override
    public String getDesc() {
        return name;
    }

    public static void main(String[] args) {
        Living l = new Monster("Jens");
        System.out.println(l);


    }
}
