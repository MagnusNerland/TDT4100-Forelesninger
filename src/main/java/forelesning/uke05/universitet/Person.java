package forelesning.uke05.universitet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Person {

	String navn;
	Collection<Emne> foreleser;
	Collection<Emne> studerer;

	public Person(String navn) {
		this.navn = navn;
		this.foreleser = new ArrayList<>();
		this.studerer = new ArrayList<>();
	}

	public String getNavn() {
		return navn;
	}

	public void leggTilEmneSomForeleser(Emne emne) {
		foreleser.add(emne);
	}

	public void leggTilEmneSomStudent(Emne emne) {
		studerer.add(emne);
	}

	public List<Emne> getForeleserEmner() {
		return new ArrayList<>(foreleser);
	}

	public List<Emne> getStudererEmner() {
		return new ArrayList<>(studerer);
	}

	@Override
	public String toString() {
		return navn;
	}
}
