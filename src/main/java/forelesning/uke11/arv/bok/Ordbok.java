package forelesning.uke11.arv.bok;

public class Ordbok extends Bok{
    
    int antallOrd;

    public Ordbok() {
        super();
    }

    public Ordbok(String tittel, int antallOrd) {
        super(tittel);
        this.antallOrd = antallOrd;
    }

    public void setAntallOrd(int antallOrd) {
        this.antallOrd = antallOrd;
    }

    public int getAntallOrd() {
        return antallOrd;
    }
    
    // Skygger over Bok.getToStringAttributes(), men bruker den!
    protected String getToStringAttributes() {
		return super.getToStringAttributes() + ", antallOrd=" + antallOrd;
	}

    @Override
    public void setTittel(String tittel) {
        System.out.println("OB.setTittel");
        if (!isValidTittel(tittel))
            throw new IllegalArgumentException("må slutte på ordbok");
        super.setTittel(tittel);
    }

    @Override
    public boolean isValidTittel(String tittel) {
        System.out.println("OB.isValidTitle");
        if (!super.isValidTittel(tittel)) {
            return false;
        }
        return tittel.endsWith("ordbok");
    }

    public static void main(String[] args) {
        

        Bok ordbok = new Ordbok("Engelsk-norsk ordbok", 33); // Hva skjer hvis du fjerner ' ordbok'?
        System.out.println("\nFør sysout:");
        System.out.println(ordbok); // Hvordan finner den ut hva den skal skrive her? 

        // Arv arver også hva de er er:
        System.out.println("Er ordbok en Bok: "+(ordbok instanceof Bok));
        System.out.println("Er ordbok en Ordbok: "+(ordbok instanceof Ordbok));
        System.out.println("Er ordbok classen Bok: "+(ordbok.getClass() == Bok.class));
        System.out.println("Er ordbok classen Ordbok: "+(ordbok.getClass() == Ordbok.class));
        
        ordbok.setTittel("Lawrence of Arabia ordbok"); // Fjern ' ordbok' og kjør.

        Bok b = new Ordbok();
        b.setTittel("Lawrence of Arabia"); // Legg på ordbok 
        // Vi bryter her Liskovs substitusjonsprinsipp!
        System.out.println(b); // Hvordan finner den ut hva den skal skrive her?
    }
}
