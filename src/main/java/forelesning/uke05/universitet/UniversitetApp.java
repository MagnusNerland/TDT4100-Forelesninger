package forelesning.uke05.universitet;

public class UniversitetApp {
    public static void main(String[] args) {
        Fakultet ime = new Fakultet("IME");
        Institutt idi = new Institutt("IDI");
        Studieprogram inf = new Studieprogram("Informatikk");

        ime.leggTilInstitutt(idi);
        ime.leggTilStudieprogram(inf);

        Emne tdt4100 = new Emne("TDT4100");
        Emne tdt4120 = new Emne("TDT4120");
        idi.leggTilEmne(tdt4100);
        idi.leggTilEmne(tdt4120);
        inf.leggTilEmne(tdt4100);
        inf.leggTilEmne(tdt4120);

        Person ada = new Person("Ada");
        Person per = new Person("Per");
        tdt4100.leggTilForeleser(ada);
        tdt4100.leggTilStudent(per);
        tdt4120.leggTilForeleser(ada);

        System.out.println("Fakultet: " + ime);
        System.out.println("  Institutt: " + ime.getInstitutt());
        System.out.println("  Studieprogram: " + ime.getStudieprogram());
        System.out.println();
        System.out.println("Institutt " + idi + " har emner: " + idi.getEmner());
        System.out.println("Studieprogram " + inf + " har emner: " + inf.getEmner());
        System.out.println();
        System.out.println("Emne " + tdt4100 + " forelesere: " + tdt4100.getForelesere());
        System.out.println("Emne " + tdt4100 + " studenter: " + tdt4100.getStudenter());
        System.out.println("Person " + ada + " foreleser: " + ada.getForeleserEmner());
        System.out.println("Person " + per + " studerer: " + per.getStudererEmner());
    }
}
