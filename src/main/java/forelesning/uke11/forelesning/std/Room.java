package forelesning.uke11.forelesning.std;

import java.util.ArrayList;
import java.util.Collection;

public class Room extends Objekt {

    String desc;
    Collection<Living> livings = new ArrayList<>();

    @Override
    public String getDesc() {  
        StringBuilder sb = new StringBuilder();
        sb.append("\n"+desc+"\n");
        sb.append("I rommet står:"+"\n");
        livings.forEach(l -> sb.append(l+"\n"));
        return sb.toString()+"\n";
    }

    public Room(String desc) {
        this.desc = desc;
    }

    public void addLiving(Living l){
        livings.add(l);
    }

    public void removeLiving(Living l){
        livings.remove(l);
    }

    
    @Override
    public String toString() {
        return getDesc();
    }

    public static void main(String[] args) {
        Room r = new Room("Pøbb");
        System.out.println(r);
        Monster m = new Monster("Årk", 7);
        Living p = new Player("Faxe");
        r.addLiving(m);
        r.addLiving(p);
        System.out.println(r);

    }
    
}
