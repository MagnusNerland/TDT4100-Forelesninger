package forelesning.uke08.i_fjor.iterator.liste;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Liste {

	public static void main(String[] args) {
		List<Integer> liste = new ArrayList<>();
		liste.add(23);
		liste.add(2);
		liste.add(55);

		// En gammeldags måte å gå igjennom en liste, med oppslag på plass.
		for (int i = 0; i < liste.size(); i++) {
			int j = liste.get(i);
			System.out.println("Tall: "+j);
		}

		// Hva om en ønsker å bare gå igjennom alle elementene, men ikke bryr seg om
		// hvilket plassnummer de har? Eller om en bruker en Collection, som ikke har .get(i)?

		// Alle klasser i Collections-rammeverket implementerer det funksjonelle
		// interfacet Iterable. Det gjør at vi kan be om å få tak i dens Iterator.
		// Et slikt objekt har to typisk bruke metoder hasNext() (finnes det et 
		// element til?) og next() (kan jeg få det neste elementet). Vi kan bruke
		// disse for å traversere alle elementene uten å bruke noe plassnummer.
		
		// Legg merke til at denne for-løkken ikke har noen 'hva gjør jeg ved neste iterasjon'
		// Dette er siden .next() dytter pekeren fremover, vi trenger ikke gjøre det en gang til. 
		for (Iterator<Integer> iterator = liste.iterator(); iterator.hasNext();) {
			Integer integer = (Integer) iterator.next();
			System.out.println("tall*2: "+integer*2);
		}
		
		// Alternativ løsning, synes den er enklere å lese:
		Iterator<Integer> it = liste.iterator();
		while (it.hasNext()){
			Integer integer = (Integer) it.next();
			System.out.println("tall*4: "+integer*4);
		}
		
		// Felles for begge disse er at vi mekker et nytt objekt av typen Iterator, som vi 
		// kaster etterpå. Det er unødvendig. For og while har allerede støtte for noe mye
		// enklere (som dere også kjenner igjen fra Python):

		for (Integer integer : liste) {
			System.out.println("tall*tall: "+integer*integer);
		}
		

		// Nå vet dere altså hva som ligger bak at vi i Python og Java kan skrive ting så enkelt!
	}
}