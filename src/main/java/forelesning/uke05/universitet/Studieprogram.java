package forelesning.uke05.universitet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Studieprogram {
	
	String kode;
	Collection<Emne> emner;
	Fakultet fakultet;

	public Studieprogram(String kode) {
		this.kode = kode;
		this.emner = new ArrayList<>();
	}

	public String getKode() {
		return kode;
	}

	public void setFakultet(Fakultet fakultet) {
		this.fakultet = fakultet;
	}

	public void leggTilEmne(Emne emne) {
		emner.add(emne);
		emne.leggTilStudieprogram(this);
	}

	public List<Emne> getEmner() {
		return new ArrayList<>(emner);
	}

	@Override
	public String toString() {
		return kode;
	}
}
