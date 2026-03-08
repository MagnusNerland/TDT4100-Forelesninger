package forelesning.uke11.abstrakt.mud.std;

import java.util.Random;

public abstract class Living extends Objekt {

    int HP;
    int strength;
    Room room;
    Random random = new Random();

    public void setRoom(Room room) {
        this.room = room;
    }

    public Room getRoom() {
        return room;
    }

    public Living(int hp, int strength) {
        HP = hp;
        this.strength = strength;
    }

    public int getHP() {
        return HP;
    }

    public void removeHP(int amount) {
        
        HP -= amount;
        if (HP < 1) {
            System.out.println(getDesc() + " dør!");
            this.getRoom().removeLiving(this);
        }
    }

    public boolean isAlive() {
        return HP > 0;
    }
    
    public void attack(Living other) {

        
        if (!isAlive())
            throw new IllegalAttackException("Du er død, "+this+"!");
        if (this.equals(other))
            throw new IllegalAttackException("Man kan ikke angripe seg selv!");
        if (this instanceof Player && other instanceof Player)
                throw new IllegalAttackException("Det er ikke PvP her!");
        if (other.getHP() < 1)
            throw new IllegalAttackException("Er ikke pent å dobbeltdrepe ting");
        
        int damage = random.nextInt(strength);
        System.out.println(this+ " klasker "+ other +
        " og gjør "+damage+" skade");
        other.removeHP(damage);
    }

    @Override
    public String toString() {
        return getDesc()+" ("+HP+")";
    }

}
