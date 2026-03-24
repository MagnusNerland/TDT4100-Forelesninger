package forelesning.uke11.abstrakt.mud;

import forelesning.uke11.abstrakt.mud.std.Living;
import forelesning.uke11.abstrakt.mud.std.Monster;
import forelesning.uke11.abstrakt.mud.std.Player;
import forelesning.uke11.abstrakt.mud.std.Room;

public class Main extends Object {
    public static void main(String[] args) {
        try {
            Room room = new Room("Pøbb");
            Player p = new Player("En distré foreleser");
            Player p2 = new Player("En annen spiller");

            Monster o = new Monster("Ork");
            Living ll = new Player("Jens");
            room.addLiving(p);
            room.addLiving(p2);
            room.addLiving(o);
            System.out.println(room);
            p.attack(o);
            o.attack(p);
            System.out.println(o);
            p2.attack(o);
            o.attack(p2);
            System.out.println(o);
            p.attack(o);
            System.out.println(room);


        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    
}
