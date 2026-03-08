[Forside](../index.md) / [Pensum](index.md)

# Objektstrukturer
*I objektorientert programmering eksisterer objekter sjeldent alene. Akkurat som i den virkelig verden må objekter interagere og samarbeide for å skape et sammenhengende system eller program.*

**Innhold:**

* [Motivasjon](#motivasjon)
* [Assosiasjoner](#assosiasjoner)
  * [Roller og multiplisiteter](#roller-og-multiplisiteter)
    * [Én-til-én (1-1)](#én-til-én-1-1)
    * [Én-til-mange (1-N)](#én-til-mange-1-n)
    * [Mange-til-mange (N-N)](#mange-til-mange-n-n)
  * [Navigerbarhet](#navigerbarhet)
* [Koding av assosiasjoner i Java](#koding-av-assosiasjoner-i-java)
  * [Unidireksjonelle assosiasjoner](#unidireksjonelle-assosiasjoner)
    * [Én-til-én assosiasjon](#én-til-én-assosiasjon)
    * [Én-til-mange assosiasjon](#én-til-mange-assosiasjon)
  * [Bidireksjonelle assosiasjoner](#bidireksjonelle-assosiasjoner)
    * [Bidireksjonell én-til-én](#bidireksjonell-én-til-én)
    * [Bidireksjonell én-til-mange](#bidireksjonell-én-til-mange)
    * [Bidireksjonell mange-til-mange](#bidireksjonell-mange-til-mange)
    * [Viktige prinsipper](#viktige-prinsipper)


## Motivasjon

De fleste programmer vil bestå av mange klasser, som det vil lages mange instanser av ved kjøring. Disse instansene vil være koblet sammen i et nettverk, også kalt objektgraf, og begreper som tilstand og oppførsel kan generaliseres til å dekke objektgrafer, ikke bare enkeltobjekter.

Det finnes hovedsaklig to grunner til å koble sammen objekter til objektstrukturer:

1. Objektstrukturer er en naturlig representasjon av verden rundt oss og dermed også dataene i en applikasjon. F.eks. vil et familietre inneholde et hierarki av objekter, med koblinger for familieforhold som giftemål/partnerskap og foreldre/barn. Dette er såkalte data- eller tilstandsorienterte klasser.

2. Mange programmer inneholder så mye funksjonalitet at en er nødt til å dele det opp i mindre, funksjonelle enheter for å få ned kompleksiteten og fordele kodingen på flere utviklere. Ved objektorientert programmering er disse funksjonelle enhetene klasser som er koblet sammen i strukturer ut fra hvordan de bruker hverandre. F.eks. vil en gjerne ha egne objekter som håndterer lagring i databaser og kommunikasjon over nett, som brukes av andre deler av programmet. Dette er såkalte tjenesteorienterte objekter.

I de fleste applikasjoner vil begge disse grunnene for oppdeling i flere klasser være relevante, dvs. en vil ha strukturer av både data- og tjenesteorienterte objekter. Og selv for de minste applikasjonene er det vanlig å i det minste ha en hovedprogramklasse, som håndterer kommunikasjonen med brukeren, og en klasse som håndterer den underliggende logikken og tilbyr dette som en tjeneste til hovedprogramklassen

## Assosiasjoner

Ved programmering av klasser for dataorienterte objektstrukturer så tar en ofte utgangspunkt i såkalte datamodeller, i form av klassediagrammer, som viser hvordan klasser (ofte kalt entiteter) er koblet sammen med assosiasjoner (ofte kalt relasjoner). En datamodell beskriver altså hvilke regler og begrensninger som gjelder for hvordan objekter kan kobles sammen under kjøring, men sier ikke hvilke som faktisk blir koblet sammen.

### Roller og multiplisiteter

En rolle er en assosiasjon sett fra perspektivet til en ene enden, altså fra den ene til den andre. Siden en assosiasjon har to ender, så har den også to roller. Roller er nødvendig fordi logikken knyttet til assosiasjonen som helhet nødvendigvis må fordeles på metoder i hver klasse, og disse metodene må ha perspektivet til klassen de er i.

Rolle-navnet brukes for å navngi metoder som implementerer logikken for assosiasjonen, altså hvordan koblinger opprettes og fjernes. Men akkurat hvilke metoder en har og hva disse gjør og dermed heter, avgjøres av det som kalles rollens multiplisitet (ofte kalt kardinalitet). Multiplisiteten til en rolle angir hvor mange koblinger som kan (eller må) gå fra et objekt i rolle-retningen.

**Merk:** Multiplisiteter kan i noen tilfeller også være null (0), noe som betyr at en kobling er valgfri.

#### Én-til-én (1-1)

En én-til-én assosiasjon betyr at ett objekt av én klasse er koblet til nøyaktig ett objekt av en annen klasse. Dette er den enkleste formen for assosiasjon.

**Eksempel:** En `Person` har ett `Pass` (passport), og et `Pass` tilhører én `Person`.

![1-1 eksempel](figurer/objektstrukturer/1-1b.png)

I dette tilfellet har `Person`-klassen en rolle som innehaver av passet, mens `Pass`-klassen har en rolle som å tilhøre en person.

#### Én-til-mange (1-N)

En én-til-mange assosiasjon betyr at ett objekt kan være koblet til flere objekter av en annen klasse.

**Eksempel:** En `Foreleser` kan undervise i flere `Emne`r , men hvert `Emne` har kun én foreleser.

![1-n eksempel](figurer/objektstrukturer/1-nb.png)

Her har `Foreleser`-klassen en samling (collection) av `Emne`-objekter, mens hvert `Emne` har en referanse til sin `Foreleser`.

#### Mange-til-mange (N-N)

En mange-til-mange assosiasjon betyr at objekter på begge sider kan være koblet til flere objekter på den andre siden.

**Eksempel:** En `Student` kan ta flere `Emne`r, og et `Emne` kan ha flere `Student`er.

![n-n eksempel](figurer/objektstrukturer/n-n.png)

Begge klasser må her ha samlinger for å håndtere flere objekter på den andre siden.

### Navigerbarhet

En assosiasjon kan være **unidireksjonell** eller **bidireksjonell**:

* **Unidireksjonell**: Kun én klasse har en referanse til den andre. Man kan navigere fra A til B, men ikke tilbake.
* **Bidireksjonell**: Begge klasser har referanser til hverandre. Man kan navigere begge veier.

**Eksempel på unidireksjonell assosiasjon:**

```
Bestilling --> Kunde
```

En `Bestilling` kjenner til sin `Kunde`, men `Kunde` har ikke nødvendigvis oversikt over alle sine bestillinger.

**Eksempel på bidireksjonell assosiasjon:**

```
Kunde <--> Bestilling
```

Både `Kunde` og `Bestilling` kjenner til hverandre. Dette gjør det enkelt å navigere i begge retninger, men krever også at man opprettholder konsistens mellom referansene.

## Koding av assosiasjoner i Java

### Unidireksjonelle assosiasjoner

#### Én-til-én assosiasjon

For en unidireksjonell 1-1 assosiasjon bruker vi en enkel instansvariabel:

```java
import java.time.LocalDate;

public class Person {
    private String navn;
    private Pass pass;  // Referanse til ett Pass-objekt
    
    public Person(String navn) {
        this.navn = navn;
    }
    
    public void setPass(Pass pass) {
        this.pass = pass;
    }
    
    public Pass getPass() {
        return this.pass;
    }
}

public class Pass {
    private String passNummer;
    private LocalDate utstedtDato;
    
    public Pass(String passNummer, LocalDate utstedtDato) {
        this.passNummer = passNummer;
        this.utstedtDato = utstedtDato;
    }
}
```

#### Én-til-mange assosiasjon

For 1-* assosiasjoner bruker vi en samling (Collection), typisk `ArrayList`:

```java
import java.util.ArrayList;
import java.util.Collection;

public class Foreleser {
    private String navn;
    private Collection<Emne> emner;  // Samling av Emne-objekter
    
    public Foreleser(String navn) {
        this.navn = navn;
        this.emner = new ArrayList<>();
    }
    
    public void leggTilEmne(Emne emne) {
        if (!this.emner.contains(emne)) {
            this.emner.add(emne);
        }
    }
    
    public void fjernEmne(Emne emne) {
        this.emner.remove(emne);
    }
    
    public Collection<Emne> getEmner() {
        return new ArrayList<>(this.emner);  // Returnerer kopi
    }
}

public class Emne {
    private String Emnekode;
    private String navn;
    
    public Emne(String Emnekode, String navn) {
        this.Emnekode = Emnekode;
        this.navn = navn;
    }
}
```

### Bidireksjonelle assosiasjoner

Ved bidireksjonelle assosiasjoner må vi sørge for at koblingene holdes konsistente i begge retninger. Dette kalles **referanseintegritet**.

#### Bidireksjonell én-til-én

For en bidireksjonell 1-1 assosiasjon må begge klasser ha referanser til hverandre og holde disse konsistente:

```java
public class Person {
    private String navn;
    private Pass pass;
    
    public Person(String navn) {
        this.navn = navn;
    }
    
    public void setPass(Pass pass) {
        // Fjern gammel kobling hvis den eksisterer
        if (this.pass != null && this.pass != pass) {
            Pass gammeltPass = this.pass;
            this.pass = null;
            gammeltPass.setPerson(null);
        }
        
        // Sett ny kobling
        this.pass = pass;
        if (pass != null && pass.getPerson() != this) {
            pass.setPerson(this);
        }
    }
    
    public Pass getPass() {
        return this.pass;
    }
}

public class Pass {
    private String passNummer;
    private LocalDate utstedtDato;
    private Person person;  // Referanse tilbake
    
    public Pass(String passNummer, LocalDate utstedtDato) {
        this.passNummer = passNummer;
        this.utstedtDato = utstedtDato;
    }
    
    public void setPerson(Person person) {
        // Fjern gammel kobling hvis den eksisterer
        if (this.person != null && this.person != person) {
            Person gammelPerson = this.person;
            this.person = null;
            gammelPerson.setPass(null);
        }
        
        // Sett ny kobling
        this.person = person;
        if (person != null && person.getPass() != this) {
            person.setPass(this);
        }
    }
    
    public Person getPerson() {
        return this.person;
    }
}
```

#### Bidireksjonell én-til-mange

```java
import java.util.ArrayList;
import java.util.Collection;

public class Foreleser {
    private String navn;
    private Collection<Emne> emner;
    
    public Foreleser(String navn) {
        this.navn = navn;
        this.emner = new ArrayList<>();
    }
    
    public void leggTilEmne(Emne emne) {
        if (!this.emner.contains(emne)) {
            this.emner.add(emne);
            emne.setForeleser(this);  // Sett bidireksjonell kobling
        }
    }
    
    public void fjernEmne(Emne emne) {
        if (this.emner.contains(emne)) {
            this.emner.remove(emne);
            emne.setForeleser(null);  // Fjern bidireksjonell kobling
        }
    }
    
    public Collection<Emne> getEmner() {
        return new ArrayList<>(this.emner);
    }
}

public class Emne {
    private String Emnekode;
    private String navn;
    private Foreleser foreleser;  // Referanse tilbake
    
    public Emne(String Emnekode, String navn) {
        this.Emnekode = Emnekode;
        this.navn = navn;
    }
    
    public void setForeleser(Foreleser foreleser) {
        // Fjern fra gammel foreleser hvis den eksisterer
        if (this.foreleser != null && this.foreleser != foreleser) {
            Foreleser gammelForeleser = this.foreleser;
            this.foreleser = null;
            gammelForeleser.fjernEmne(this);
        }
        
        // Sett ny foreleser
        this.foreleser = foreleser;
        if (foreleser != null && !foreleser.getEmner().contains(this)) {
            foreleser.leggTilEmne(this);
        }
    }
    
    public Foreleser getForeleser() {
        return this.foreleser;
    }
}
```

#### Bidireksjonell mange-til-mange

For en bidireksjonell mange-til-mange assosiasjon må begge klasser ha samlinger og sørge for at koblingene holdes konsistente i begge retninger:

```java
import java.util.ArrayList;
import java.util.Collection;

public class Student {
    private String navn;
    private Collection<Emne> emner;
    
    public Student(String navn) {
        this.navn = navn;
        this.emner = new ArrayList<>();
    }
    
    public void leggTilEmne(Emne emne) {
        if (!this.emner.contains(emne)) {
            this.emner.add(emne);
            emne.leggTilStudent(this);  // Sett bidireksjonell kobling
        }
    }
    
    public void fjernEmne(Emne emne) {
        if (this.emner.contains(emne)) {
            this.emner.remove(emne);
            emne.fjernStudent(this);  // Fjern bidireksjonell kobling
        }
    }
    
    public Collection<Emne> getEmner() {
        return new ArrayList<>(this.emner);
    }
}

public class Emne {
    private String emnekode;
    private String navn;
    private Collection<Student> studenter;
    
    public Emne(String emnekode, String navn) {
        this.emnekode = emnekode;
        this.navn = navn;
        this.studenter = new ArrayList<>();
    }
    
    public void leggTilStudent(Student student) {
        if (!this.studenter.contains(student)) {
            this.studenter.add(student);
            student.leggTilEmne(this);  // Sett bidireksjonell kobling
        }
    }
    
    public void fjernStudent(Student student) {
        if (this.studenter.contains(student)) {
            this.studenter.remove(student);
            student.fjernEmne(this);  // Fjern bidireksjonell kobling
        }
    }
    
    public Collection<Student> getStudenter() {
        return new ArrayList<>(this.studenter);
    }
}
```

#### Viktige prinsipper

1. **Konsistens**: Når en kobling opprettes eller fjernes, må begge sider oppdateres.
2. **Unngå sykliske kall**: Pass på at metoder ikke kaller hverandre i en uendelig løkke ved å sjekke om koblingen allerede eksisterer.
3. **Innkapsling**: Returner kopier av samlinger for å beskytte intern tilstand.
4. **Validering**: Sjekk for `null`-verdier og duplikater før koblingene opprettes.
5. **Bryte assosiasjoner**: Assosiasjoner kan brytes ved å sette en referansevariabel til `null`. For eksempel, `person.setPass(null)` bryter koblingen mellom en person og deres pass. Ved bidireksjonelle assosiasjoner må setter-metoden håndtere dette og oppdatere begge sider av assosiasjonen.
