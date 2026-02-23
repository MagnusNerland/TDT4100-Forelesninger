package forelesning.uke09.iostreams;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Klasse som viser ulike måter å lese data fra fil ved bruk av java.nio.
 * Målet er å vise moderne NIO og Streams API.
 */
public class Flerkamp {

	private List<Deltaker> deltakere = new ArrayList<>();
	
	/**
	 * Den enkleste NIO-måten: Files.readAllLines().
	 * Leser hele filen i én operasjon inn i en liste med strenger.
	 */
	private void readFileReadAllLines() {
		Path path = Path.of("src", "main", "java", "forelesning", "uke09", "iostreams", "flerkamp.txt");
		
		try {
			List<String> lines = Files.readAllLines(path);
			
			// Vi hopper over linje 0 (header) og prosesserer resten
			for (int i = 1; i < lines.size(); i++) {
				String[] cols = lines.get(i).split(",\\s*");
				deltakere.add(fromCols(cols));
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	} 

	/**
	 * Den mest moderne og effektive måten for store filer: Files.lines().
	 * Her behandler vi filen som en strøm av data som transformeres.
	 */
	private void readFileStreamsAPI() {
		Path path = Path.of("src", "main", "java", "forelesning", "uke09", "iostreams", "flerkamp.txt");

		try (var lines = Files.lines(path)) {
			this.deltakere = lines
				.skip(1)                          // Hopper over overskriften
				.map(l -> l.split(",\\s*"))       // Splitter hver linje til et array
				.map(this::fromCols)              // Mapper hvert array til et Deltaker-objekt
				.toList();                        // Samler alle i en liste
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Bruk av Scanner med NIO. 
	 * 
	 * Scanner er mer fleksibel for parsing av "tokens" i stedet for hele linjer.
	 * Den tar en {@link java.lang.Readable} som kilde. Her er det en BufferedReader,
	 * som er en NIO-måte å lese tekstfiler på.
	 */
	private void readFileWithScanner() {
		Path path = Path.of("src", "main", "java", "forelesning", "uke09", "iostreams", "flerkamp.txt");
		
		try (Scanner scanner = new Scanner(Files.newBufferedReader(path))) {
			scanner.useDelimiter("\n");
			
			if (scanner.hasNext()) {
				scanner.next(); // Skip header
			}
			
			while (scanner.hasNext()) {
				String line = scanner.next();
				deltakere.add(fromCols(line.split(",\\s*")));
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Den "klassiske" Scanner-måten: lese tokens direkte.
	 * Her parser vi verdiene rett til variabler og objekter uten manuelt split-arbeid.
	 * NB! {@link java.util.Scanner} er ømfintlig for komma/punktum som desimalskilletegn.
	 */
	private void readFileWithScannerTokens() {
		Path path = Path.of("src", "main", "java", "forelesning", "uke09", "iostreams", "flerkamp.txt");
		
		try (Scanner scanner = new Scanner(Files.newBufferedReader(path))) {
			// Setter Scanneren til å godta "." som desimalskilletegn (viktig for doubles)
			scanner.useLocale(java.util.Locale.ROOT);
			// scanner.useLocale(Locale.of("nb", "NO")); // Alternativt, for norsk format
			
			// Skilletegn er enten komma (med valgfritt mellomrom) ELLER linjeskift
			scanner.useDelimiter(",\\s*|\r?\n"); 
			
			scanner.nextLine(); // Hopper over header-linjen
			
			while (scanner.hasNext()) {
				// Her parser vi variabler direkte fra filen!
				String navn = scanner.next();
				int poker = scanner.nextInt();
				double highjump = scanner.nextDouble();
				int balloon = scanner.nextInt();
				int sausage = scanner.nextInt();
				String breath = scanner.next(); // Siste kolonne (streng-format)
				
				deltakere.add(new Deltaker(navn, poker, highjump, balloon, sausage, breath));
			}
		} catch (IOException | java.util.InputMismatchException e) {
			System.err.println("Feil under parsing av tokens: " + e.getMessage());
			e.printStackTrace();
		}
	}

	private Deltaker fromCols(String...cols) {
		return new Deltaker(cols[0], Integer.parseInt(cols[1]), 
				Double.parseDouble(cols[2]), Integer.parseInt(cols[3]), 
				Integer.parseInt(cols[4]), cols[5]);
	}

	public static void main(String[] args) {
		Flerkamp fk = new Flerkamp(); 
		
		// fk.readFileReadAllLines(); 
		// fk.readFileStreamsAPI(); 
		// fk.readFileWithScanner();
		fk.readFileWithScannerTokens();

		System.out.println("Antall deltakere lest inn: " + fk.deltakere.size());
		
		if (!fk.deltakere.isEmpty()) {
			System.out.println("Eksempel på deltaker: " + fk.deltakere.get(0));
		}
	}

	@Override
	public String toString() {
		return "Flerkamp [deltakere=" + deltakere + "]";
	}
}
