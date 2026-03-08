package forelesning.uke10.forelesningskode.taylor;

import java.util.ArrayList;
import java.util.Collection;

public class Taylor {
    
    String hairColour;

    public String getHairColour() {
        return hairColour;
    }

    public void setHairColour(String hairColour) {
        this.hairColour = hairColour;
    }


    public static void main(String[] args) {
        Taylor t = new Taylor();
        t.setHairColour("svart");
        System.out.println(t.getHairColour());
        t.setHairColour("cyan");
        System.out.println(t.getHairColour());
    }
}
