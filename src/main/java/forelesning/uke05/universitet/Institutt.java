package forelesning.uke05.universitet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Institutt {

	String kode;
	Collection<Emne> emner;
	Fakultet fakultet;

	public Institutt(String kode) {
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
		emne.setAnsvarligInstitutt(this);
	}

	public List<Emne> getEmner() {
		return new ArrayList<>(emner);
	}

	@Override
	public String toString() {
		return kode;
	}
}
