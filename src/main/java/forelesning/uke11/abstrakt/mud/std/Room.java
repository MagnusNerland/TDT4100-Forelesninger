package forelesning.uke11.abstrakt.mud.std;

import java.util.ArrayList;
import java.util.Collection;

public class Room extends Objekt {

    String desc;

    Collection<Living> livings = new ArrayList<>();
    
    public Room(String desc) {
        this.desc = desc;
    }

    @Override
    public String getDesc() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n"+desc+"\n");
        sb.append("I rommet står:"+"\n");
        livings.forEach(l -> sb.append(l.getDesc()+"\n"));
        return sb.toString()+"\n";
    }


    public void addLiving(Living living) {
        livings.add(living);
        living.setRoom(this);
    }

    public void removeLiving(Living living) {
        if (livings.contains(living))
            livings.remove(living);
    }

    @Override
    public String toString() {
        return getDesc();
    }
}
