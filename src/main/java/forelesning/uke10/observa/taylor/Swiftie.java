package forelesning.uke10.observa.taylor;

public class Swiftie implements IObsessed{
    
    String hairColour;
    int hairLength;

    public int getHairLength() {
        return hairLength;
    }

    public void setHairLength(int hairLength) {
        this.hairLength = hairLength;
    }

    public void setHairColour(String hairColour) {
        this.hairColour = hairColour;
    }

    public String getHairColour() {
        return hairColour;
    }

    @Override
    public void statusUpdated(Taylor t, String what) {
        if (what.equals("colour")) {
            this.setHairColour(t.getHairColour());
        }
    }

    @Override
    public String toString() {
        return "Follow [hairColour=" + hairColour + ", hairLength=" + hairLength + "]";
    }

    
}
