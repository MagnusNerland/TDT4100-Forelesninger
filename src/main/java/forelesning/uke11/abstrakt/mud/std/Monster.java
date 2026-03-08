package forelesning.uke11.abstrakt.mud.std;

public class Monster extends Living {

    String type;

    public Monster(String type) {
        super(10, 5);
        this.type = type;
    }

    @Override
    public String getDesc() {
        return type;
    }    
}
