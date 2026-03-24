package forelesning.uke11.forelesning.std;

import forelesning.uke11.arv.Living;

public class Player extends Living {

    public Player(String name) {
        super(10, 10);
        this.name = name;
    }



    String name;

    

    @Override
    public String getDesc() {
        return name;
    }

    public static void main(String[] args) {
        Player p = new Player("Faxe");
        System.out.println(p);
    }
    
}
