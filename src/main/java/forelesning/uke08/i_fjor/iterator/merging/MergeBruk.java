package forelesning.uke08.i_fjor.iterator.merging;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class MergeBruk implements Iterable<String>{
	Collection<String> liste1;
	Collection<String> liste2;

	public MergeBruk(Collection<String> liste1, Collection<String> liste2) {
		this.liste1 = liste1;
		this.liste2 = liste2;
	}

	public static void main(String[] args) {
		List<String> liste1 = Arrays.asList("a","b","c","d","e","f","g");
		List<String> liste2 = Arrays.asList("A","B","C","D","E");
		
		MergeBruk mb = new MergeBruk(liste1, liste2);

		for (String string : mb) {
			System.out.println("Så kommer "+string);
		}

		// Man kan også velge å ikke bruke at MB implementerer Iterable, og bruke
		// MergingIterator selv.

		// Iterator<String> it = new MergingIterator(liste1.iterator(), liste2.iterator());
		// while (it.hasNext()) {
		// 	System.out.println("Gjør det sjæl: "+it.next());
		// }
	}

	@Override
	public Iterator<String> iterator() {
		return new MergingIterator(liste1.iterator(), liste2.iterator());
	}
}
