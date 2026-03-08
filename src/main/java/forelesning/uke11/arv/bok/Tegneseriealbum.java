package forelesning.uke11.arv.bok;

public class Tegneseriealbum extends Bok {

	int antallStriper;


	public Tegneseriealbum(String tittel, int antallStriper) {
		super(tittel); // Merk at vi bruker Bok sin konstruktør, for å sjekke tittelkorrekthet
		// Men vi kunne ha 
		this.antallStriper = antallStriper;
	}

	public int getAntallStriper() {
		return antallStriper;
	}

	// Denne kalles når en Bok kalles med toString().
	protected String getToStringAttributes() {
		return super.getToStringAttributes() + ", antallStriper=" + antallStriper;
	}

	public void setAntallStriper(int antallStriper) {
		this.antallStriper = antallStriper;
	}

	public static void main(String[] args) {
		Bok tegneseriealbum = new Tegneseriealbum("Asterix og romerne", 43);
		// Vi kan ikke kalle tegneseriealbum.getAntallStriper, men siden toString kaller
		// toString overskygget i Tegneseriealbum vises det allikevel:
		// System.out.println(tegneseriealbum); 

		if (tegneseriealbum instanceof Bok) {
			System.out.println(tegneseriealbum.getClass());
		}
		System.out.println((Tegneseriealbum) tegneseriealbum);
	}

}
