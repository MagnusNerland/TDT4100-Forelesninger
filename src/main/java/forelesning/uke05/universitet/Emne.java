package forelesning.uke05.universitet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Emne {

	String kode;
	Collection<Person> forelesere;
	Collection<Person> studenter;
	Collection<Studieprogram> iStudieprogram;
	Institutt ansvarlig;

	public Emne(String kode) {
		this.kode = kode;
		this.forelesere = new ArrayList<>();
		this.studenter = new ArrayList<>();
		this.iStudieprogram = new ArrayList<>();
	}

	public String getKode() {
		return kode;
	}

	public void setAnsvarligInstitutt(Institutt institutt) {
		this.ansvarlig = institutt;
	}

	public void leggTilForeleser(Person person) {
		forelesere.add(person);
		person.leggTilEmneSomForeleser(this);
	}

	public void leggTilStudent(Person person) {
		studenter.add(person);
		person.leggTilEmneSomStudent(this);
	}

	public void leggTilStudieprogram(Studieprogram studieprogram) {
		iStudieprogram.add(studieprogram);
	}

	public List<Person> getForelesere() {
		return new ArrayList<>(forelesere);
	}

	public List<Person> getStudenter() {
		return new ArrayList<>(studenter);
	}

	public List<Studieprogram> getStudieprogram() {
		return new ArrayList<>(iStudieprogram);
	}

	@Override
	public String toString() {
		return kode;
	}
}
