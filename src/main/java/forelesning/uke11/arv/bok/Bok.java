package forelesning.uke11.arv.bok;

public class Bok {
    protected String tittel; 
	private String specialCharacters = " -,.%";

	public Bok() {
    }

    public Bok(String tittel) {
		setTittel(tittel);
	}

	public String getTittel() {
		return tittel;
	}

	protected String getToStringAttributes() {
		return "tittel=" + tittel;	}
	
    @Override
	public String toString() {
		return getToStringAttributes();
	}

    public void setTittel(String tittel) {
		System.out.println("Bok.setTittel");
        if (!isValidTittel(tittel)) {
			throw new IllegalArgumentException(tittel+" er ikke en gyldig boktittel.");
		}
		this.tittel = tittel;

    }

	public boolean isValidTittel(String tittel) {
		System.out.println("Bok.isValidTittel");
        for (int i = 0; i < tittel.length(); i++) {
            char c = tittel.charAt(i);
            if (! (Character.isLetter(c) || Character.isDigit(c) || 
                    specialCharacters.indexOf(c) >= 0)) {
                return false;
            }
        }
        return true;

    }

    public static void main(String[] args) {
		Bok bok = new Bok("Titten tei på eventyr");
		System.out.println("bok: "+bok);

		Bok nah = new Bok(); // Går dette?
		System.out.println("Går dette: "+nah);
		
		// // Sjekk av tittel i setTitle, som kalles i konstruktøren
		// Bok bok2 = new Bok("Hei{");
		// System.out.println(bok2); // Vil utløse unntak
	}
}
