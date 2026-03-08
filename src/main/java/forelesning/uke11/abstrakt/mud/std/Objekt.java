package forelesning.uke11.abstrakt.mud.std;

public abstract class Objekt {

    public abstract String getDesc();

    public String toString() {
        return "Objekt: "+this.getClass().getName();
    }
}
