package forelesning.uke10.observa.taylor;

import java.util.ArrayList;
import java.util.Collection;

public class Taylor {
    
    String hairColour;
    Collection<Swiftie> swifties = new ArrayList<>();
    int hairLength;

    private void setColour(String colour) {
        this.hairColour = colour;
        this.updateListeners("colour");
    }

    public void setHairLength(int hairLength) {
        this.hairLength = hairLength;
        this.updateListeners("length");
    }

    public int getHairLength() {
        return hairLength;
    }

    private void updateListeners(String what) {
        this.swifties.forEach(l -> l.statusUpdated(this, what));
    }

    public String getHairColour() {
        return hairColour;
    }

    public void addListener(Swiftie f) {
        this.swifties.add(f);
    }

    public static void main(String[] args) {
        Taylor t = new Taylor();
        Swiftie s = new Swiftie();
        t.addListener(s);
        t.setColour("svart");
        t.setHairLength(23);
        System.out.println(t.getHairColour());
        System.out.println("f: "+s.getHairColour());
        t.setColour("cyan");
        System.out.println(t.getHairColour());
        System.out.println("f: "+s.getHairColour());

    }
}
