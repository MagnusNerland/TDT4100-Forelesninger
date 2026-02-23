package forelesning.uke09.iostreams;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;


/*
 * En av mange måter en kan lagre til fil - 
 * denne utnytter grensesnittet Serializable
 * Tilsvarer Python sin pickle, men er mer eksplisitt, og
 * krever at klasser som skal lagres implementerer Serializable.
 */
public class Dyrehage implements Serializable {

	/**
	 * Brukes for å sikre at vi leser og skriver samme versjon av klassen.
	 */
	private static final long serialVersionUID = 1L;

	private Collection<Dyr> dyr = new ArrayList<>();

	public void leggTil(Dyr dyr) {
		this.dyr.add(dyr);
	}

	@Override
	public String toString() {
		String tmp = "";
		for (Dyr dyr2 : dyr) {
			tmp += dyr2 + "\n";
		}
		return tmp;
	}

	public static void main(String[] args) {
		Dyrehage dh = new Dyrehage();
		dh.leggTil(new Dyr("Ku", "mø", 4));
		dh.leggTil(new Dyr("Katt", "mjau", 4));
		dh.leggTil(new Dyr("Flaggermus", "pip", 2));

		// System.out.println(dh);
		dh.writeObjectToFileNIO(dh.dyr);
		// dh.readObjectFromFile();
		dh.ReadObjectFromFileNIO();
		System.out.println(dh);

	}

	/**
	 * Leser objekt binært (som bytes) fra en fil angitt med filsti. 
	 * 
	 * NB! Her har vi brukt en absolutt filsti, som må tilpasses den maskinen du kjører på.
	 * Det er ikke så lurt, og det er bedre å bruke relativ sti, eller annen mekanisme for å finne frem til filen,
	 * som i ReadObjectFromFileNIO.
	 * Bruker ikke try-with-resources.
	 */
	public void readObjectFromFile() { 

		Path path = Path.of("src", "main", "java", "forelesning", "uke09", "iostreams", "dyrehage.binary");

	    FileInputStream fileIn = null;       // de må deklareres utenfor try-blokken for å kunne lukke den
    	ObjectInputStream objectIn = null;   // senere i finally-blokken, selv om det oppstår en feil under lesingen.

		try {

			fileIn = new FileInputStream(path.toFile());         // Åpner filen for lesing av bytes. 

			objectIn = new ObjectInputStream(fileIn);   // Pakker inn FileInputStream i en ObjectInputStream,
														// som håndterer deserialisering av objekter fra bytes.

			Object obj = objectIn.readObject();
			this.dyr = (Collection<Dyr>) obj; 
			System.out.println("The Object has been read from the file");

		} catch (Exception ex) {  // Ikke anbefalt å håndtere alle unntak på denne måten, kan maskere andre problemer
			ex.printStackTrace();
		
		} finally {    // Finally kjøres alltid, uansett om det oppstår en feil eller ikke, og er et godt sted å lukke ressurser som filer.
			// Vi trenger en ny try her for å lukke filen, siden det kan oppstå en feil under lukking også,
			// og vi vil ikke at det skal stoppe programmet.
			try {
				if (objectIn != null) {
					objectIn.close(); // Dette lukker også fileIn automatisk
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
			System.out.println("Ferdig med å lese fra fil!");
		}
	}

	/**
	 * Leser bytes som readObjectFromFile over, med med bruk av NIO.
	 * 
	 * Bruker System-egenskaper for å finne hjemmekatalog, og lagrer filen der. Viser nøstede
	 * try-blokker, og bruk av
	 * try-with-resources for å sikre at filen lukkes automatisk, og unngår dermed behovet for en finally-blokk.
	 */
	public void ReadObjectFromFileNIO() {
		try {

			String userHome = System.getProperty("user.home");
			// String workingDir = System.getProperty("user.dir");
			// String tempDir = System.getProperty("java.io.tmpdir");

			System.out.println("Leser fra : " + userHome);
			Path path = Paths.get(userHome, "temp", "dyrehage.binary"); // Bruker userHome som base for filsti 

			if (!Files.exists(path)) {
				System.out.println("Denne filen finnes ikke: " + path);
				return;
			}
			System.out.println("Path: " + path);

			try (ObjectInputStream objectIn = new ObjectInputStream(Files.newInputStream(path))) {
				Object obj = objectIn.readObject();

				// neste linje får et varsel, men typesjekken her er litt utenfor pensum.
				this.dyr = (Collection<Dyr>) obj; // Assuming 'dyr' is the target field
			}
			// Her har vi ikke lagt til en catch for IOException,
			// try-with-resources vil håndtere lukking av filen selv om det oppstår en feil under lesingen,
			// Husk at unntak "bobler" oppover, slik at de håndteres av første catch-blokk som matcher unntakstypen.
			// siden try-with-resources vil håndtere lukking av filen selv om det oppstår en feil under lesingen,

		} catch (IOException | ClassNotFoundException ex) {
			ex.printStackTrace();
		}
	}

	
	/**
	 * Skriver et objekt til fil som bytes, ved hjelp av ObjectOutputStream, som håndterer serialisering av objekter til bytes.
	 * 
	 * Bruker absolutt filsti, og ikke try-with-resources, som vi bør gjøre. Her har vi heller ikke lagt lukking
	 * i en finally-blokk som håndterer, som burde vært gjort her hvis en ikke har try-with-resources.  
	 */
	public void writeObjectToFile(Object serObj) {

		try { // Dette eksempelet bruker en absolutt sti. Den med nio bruker relativ (hjemmekatalog)
		
			Path path = Path.of("src", "main", "java", "forelesning", "uke09", "iostreams", "dyrehage.binary");
		
			FileOutputStream fileOut = new FileOutputStream(path.toFile());           // oppretter fil, bytes-basert strøm .

			// Pakker inn FileOutputStream i en ObjectOutputStream, som håndterer serialisering av objekter til bytes:
			ObjectOutputStream objectOut = new ObjectOutputStream(fileOut);  

			objectOut.writeObject(serObj);     // Serialiser!! (binær lagring)
			objectOut.close();                 // lukk filen/strømmen

			System.out.println("Alle dyrene lagret til fil!");

		} catch (IOException ex) {
			ex.printStackTrace();
		}
	}

	/**
	 * Skriver et objekt til fil som bytes, ved hjelp av ObjectOutputStream, som håndterer serialisering av objekter til bytes.
	 * 
	 * Bruker NIO for å finne hjemmekatalog og lage filstien.
	 * Bruker try-with-resources for å sikre at filen lukkes automatisk, og unngår dermed behovet for en finally-blokk.
	 */
	public void writeObjectToFileNIO(Object serObj) {
		
		try {
			String userHome = System.getProperty("user.home");
			System.out.println("Hjemmekatalog: " + userHome);
			Path filePath = Paths.get(userHome, "temp", "dyrehage.binary"); // relative sti temp/dyrehage.binary fra hjemmekatalogen

			// Lager nødvendige mapper hvis de ikke finnes, før vi prøver å skrive til filen. Dette unngår feil hvis "temp" mappen ikke finnes.
			Files.createDirectories(filePath.getParent());

			// Lag FileOutputStream and ObjectOutputStream with NIO path
			try (ObjectOutputStream objectOut = new ObjectOutputStream(Files.newOutputStream(filePath))) {
				objectOut.writeObject(serObj);
				System.out.println("Alle dyrene lagret til filen " + filePath);
			}

		} catch (IOException ex) {
			ex.printStackTrace();
		}
	}

}
