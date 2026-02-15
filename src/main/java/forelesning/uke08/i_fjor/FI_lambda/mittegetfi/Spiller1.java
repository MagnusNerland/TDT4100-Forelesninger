package forelesning.uke08.i_fjor.FI_lambda.mittegetfi;

public class Spiller1 implements SpillInterface{

    @Override
    public void spill(String hva) {
        System.out.println("Jeg spiller på en "+hva);        
    }
    
}
