package forelesning.uke11.forelesning.std;

public class Monster extends Living{

    String type;

    public Monster(String type, int stat) {
        super(stat, stat);
        this.type = type;
    }




    @Override
    public String getDesc() {
        return type;

    }
    
    public static void main(String[] args) {
        Monster m = new Monster("Årk", 7);
        System.out.println(m);
        
    }

}
