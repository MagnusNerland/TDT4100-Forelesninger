package forelesning.uke11.forelesning.std;

public abstract class Objekt extends Object {

    public abstract String getDesc();

    @Override
    public String toString() {
        return "Objekt: "+this.getClass().getName();
    }
    
}
