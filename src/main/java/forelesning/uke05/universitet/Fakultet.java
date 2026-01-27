package forelesning.uke05.universitet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Fakultet {
	
	String kode;
	Collection<Studieprogram> eierStudieProgram;
	Collection<Institutt> eierInstitutt;

	public Fakultet(String kode) {
		this.kode = kode;
		this.eierStudieProgram = new ArrayList<>();
		this.eierInstitutt = new ArrayList<>();
	}

	public String getKode() {
		return kode;
	}

	public void leggTilStudieprogram(Studieprogram studieprogram) {
		eierStudieProgram.add(studieprogram);
		studieprogram.setFakultet(this);
	}

	public void leggTilInstitutt(Institutt institutt) {
		eierInstitutt.add(institutt);
		institutt.setFakultet(this);
	}

	public List<Studieprogram> getStudieprogram() {
		return new ArrayList<>(eierStudieProgram);
	}

	public List<Institutt> getInstitutt() {
		return new ArrayList<>(eierInstitutt);
	}

	@Override
	public String toString() {
		return kode;
	}
}
