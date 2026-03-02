package forelesning.uke10.delegering.boss;

public class Boss extends Worker {

	Worker secretary;
	
	@Override
	public String work() {

		if (this.secretary != null) {
			return secretary.work();
		}
		return "Boss doin' work";

	}

	public void setSecretary(Worker secretary) {
		this.secretary = secretary;
	}


	public static void main(String[] args) {
		Boss boss = new Boss();
		System.out.println(boss.work());
		
		// Sekretæren her dør når sjefen dør - komposisjon
		// Sekretær er en DEL AV boss (selv om det legges inn via konstruktøren)
		boss.setSecretary(new Secretary()); 
		System.out.println(boss.work());
		
		// Hvis sekretæren hadde blitt brukt i andre deler av systemet 
		// ville det i stedet vært aggregering - boss HAR en sekretær
		// Feks
		Secretary sec = new Secretary();
		boss.setSecretary(sec);
		// <...>
		// sec.doSomething();

	}
}
