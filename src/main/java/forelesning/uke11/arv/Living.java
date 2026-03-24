package forelesning.uke11.arv;

import forelesning.uke11.forelesning.std.Objekt;
import forelesning.uke11.forelesning.std.Room;

public abstract class Living extends Objekt {
    
    int HP;
    int strength;
    Room room;

    public void setRoom(Room room) {
        this.room = room;
    }

    public Room getRoom() {
        return room;
    }

    public int getHP() {
        return HP;
    }


    public Living(int hP, int strength) {
        HP = hP;
        this.strength = strength;
    }

    @Override
    public String toString() {
        return getDesc()+" ("+getHP()+")";
    }
}
