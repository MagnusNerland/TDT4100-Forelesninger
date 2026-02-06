[Forside](../../index.md) / [Forelesninger](../index.md) / [Uke 7](index.md)
# Uke 7 – Forberedelse 🧭  
**Tema:** Videre arbeid på `interface`, samt fokus på `Comparable<T>` og `Comparator<T>`

## Slik bruker du denne preflighten ⏱️
- Bruk **45 minutter** før forelesning/øvingsforelesning.
- Målet er **oversikt**, en **mental modell**, og å bli klar til å lese/øve effektivt.
- Dette er ikke en full erstatning for forelesning/pensum, men en **go-to** for å komme i gang riktig.

## Læringsmål 🎯
Etter denne preflighten skal du i større grad kunne:

1. Forklare hva et `interface` er: en **kontrakt** (metodesignaturer + regler for oppførsel). 
2. Forklare hvorfor `interface` er nyttig: vi kan si *“jeg trenger et objekt som kan dette”* uten å binde oss til en konkret klasse.   
3. Skille mellom `Comparable<T>` og `Comparator<T>`, og når vi bruker hva. 
4. Implementere **naturlig sortering** med `Comparable<T>` (typisk: klassen sammenligner seg selv).  
5. Lage **alternative sorteringer** med `Comparator<T>` (støtteklasser som definerer ulike ordninger).  

## Hvordan dette bygger på forrige uke 🧩
I uke 6 introduserte vi `interface` og idéen om å **kode mot et grensesnitt** (kontrakt), ikke en bestemt implementasjon. Vi snakket også om Collections-rammeverket, som bruker `interface` for å tilby generelle datastrukturer (List, Set, Map) uavhengig av implementasjon. 


I uke 7 tar vi forståelsen vår et steg videre, og ser på hvordan vi kan bruke `interface` til å “plugge inn” regler i generelle algoritmer, spesielt **sortering**. Fokuset vil være på to viktige interface i Java: `Comparable<T>` og `Comparator<T>`, som lar oss definere hvordan objekter skal sammenlignes og sorteres. Dette er veldig nyttig når vi jobber med lister av objekter som skal ordnes på ulike måter.

## Kjerneidéen: “plugge inn” sammenligningsregelen 🔌🧠
Vi starter med å raskt skille mellom to konsepter i sortering:
1. **Algoritmen**: hvordan vi faktisk sorterer (f.eks. boblesortering, quicksort, mergesort). Her legger vi ikke vårt fokus. 
2. **Sammenligningsregelen**: hva betyr det at ett objekt er “mindre enn” et annet? Her legger vi fokuset vårt. 

Vi ønsker denne uken å forstå hvordan vi kan “plugge inn” ulike sammenligningsregler i generelle sorteringsalgoritmer. Dette er en typisk bruk av `interface`: vi lager en kontrakt for “sammenligning”, og lar ulike implementasjoner gi ulike regler. Vi bryr oss altså ikke om hvordan sorteringen skjer, det tas i TDT4120 - Algoritmer og datastrukturer! 

### En analogi 🔧
Før vi går videre, tar vi raskt for oss en analogi for å styrke forståelsen vår av `interface` og “kode mot interface”. Det er lurt å tenke på `interface` som en **sertifisering**:  
Du trenger noen som kan stelle plenen din om sommeren. Da ønsker du en gartner som er “godkjent” for jobben, ikke nødvendigvis en bestemt person (selv om dette også selvfølgelig vil spille inn i virkeligheten). På samme måte kan koden si: *“jeg trenger et objekt som kan sammenligne”*, uten å vite hvilken klasse det er. 

---

## `Comparable<T>` vs `Comparator<T>` – forskjellen du må ha helt klart ✅

Comparable og comparator er begge `interface` i Java som brukes for å definere hvordan objekter skal sammenlignes og sorteres. Begge grensesnittene har én metode, som returnerer et tall som indikerer rekkefølgen mellom to objekter. 

### `Comparable<T>`: “Naturlig” rekkefølge (inne i klassen)
Comparable<T> er i seg selv et `interface` klasser kan implementere. Vi skriver `Class implements Comparable<T>` i klasse-definisjonen for å indikere at klassen kan sammenlignes med andre objekter av samme type `T`. `T` er ofte klassen selv, f.eks. `Person implements Comparable<Person>`, og du trenger ikke bli skremt av den store `T` nå, det er kun en placeholder. 

Viktig punkter om `Comparable<T>`:
- Implementeres av **objektene som skal sorteres**.  
- Har én metode:
  ```java
  int compareTo(T other)
  ```
- Sammenligner `this` (altså objektet metoden kalles på) mot other:
    - `< 0` returneres hvis `this` er “mindre” enn other, og da kommer `this` før i sorteringen
    - `== 0` returneres hvis de er like, og da har de samme rekkefølge
    - `> 0` returneres hvis `this` er “større” enn other, og da kommer `this` etter i sorteringen


**Typisk når**: det finnes én “mest naturlig” sortering for klassen (f.eks. alfabetisk på navn, eller stigende på ID).

### `Comparator<T>`: “Alternativ” rekkefølge (utenfor klassen)
Comparator<T> er også et `interface`, men her skriver vi `Class implements Comparator<T>` i en **støtteklasse** som definerer en sammenligningsregel for objekter av type `T`. Vi implementerer altså ikke sammenligningen i selve klassen `T`, men i en egen klasse. Dette vil gås gjennom i mer detalj denne uken, så ikke fortvil hvis du ikke helt ser for deg hvordan dette fungerer ennå. 
Dette betyr uansett at vi kan lage flere forskjellige comparator-klasser for samme type `T`, hver med sin egen måte å sammenligne på. Hvis vi har en `Person`-klasse, kan vi for eksempel lage én comparator for å sortere på alder (`PersonAgeComparator` feks), og en annen for å sortere på høyde (`PersonHeightComparator` feks), og kalle dem etter behov.

Viktige punkter om `Comparator<T>`:
- Implementeres ofte av en støtteklasse som definerer en sortering for en annen type. 

- Har én metode:

    ```java
    int compare(T o1, T o2)
    ```

- Sammenligner to objekter `o1` og `o2`:
    - `< 0` returneres hvis `o1` er “mindre” enn `o2`, og da skal `o1` komme før i sorteringen
    - `== 0` returneres hvis de er like, og da har `o1` og `o2` samme rekkefølge
    - `> 0` returneres  hvis `o1` er “større” enn `o2`, og da skal `o1` komme etter i sorteringen

**Typisk når**: vi vil ha flere sorteringer av samme type (f.eks. Person sortert på alder, høyde, etternavn+fornavn, etc.). 

### Hvordan sortering faktisk brukes i Java 🧺
Mange sorteringsmetoder trenger en List, ikke bare en “generell samling”. (Det er derfor du ofte ser sortering på List-nivå.) 

Du får ofte to varianter:
1. Sorter med naturlig orden (krever Comparable)
2. Sorter med en gitt Comparator (gir fleksibilitet)

### Mini-eksempler (les for idéen, ikke for å pugge) 💡
**1) Comparable: Person “sorteres naturlig” alfabetisk**

```java
public class Person implements Comparable<Person> {
    private final String firstName;
    private final String lastName;

    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public int compareTo(Person other) {
        int last = this.lastName.compareTo(other.lastName);
        if (last != 0) return last;
        return this.firstName.compareTo(other.firstName);
    }
}
```

Dette er i tråd med “Person skal sorteres alfabetisk (etternavn, så fornavn)”-oppgaven. 

Du observerer kanskje at `compareTo`-metoden bruker `String` sin egen `compareTo`-metode for å sammenligne navn. Dette er et eksempel på gjenbruk av eksisterende sammenligningslogikk. Om det er forvirrende, ikke fortvil, vi går gjennom dette i større grad på forelesning, øvingsforelesning og øving. 

**2) Comparator: Person sorteres etter alder (alternativ ordning)**

```java
import java.util.Comparator;

public class PersonAgeComparator implements Comparator<Person> {
    @Override
    public int compare(Person p1, Person p2) {
        return Integer.compare(p1.getAge(), p2.getAge());
    }
}
```

Dette matcher idéen om å lage egne comparator-klasser for ulike sorteringer. Vi kan så bruke denne comparatoren når vi ønsker å sortere personer etter alder i en `Person`-liste feks. Igjen ser vi at vi gjenbruker `Integer.compare(...)` for å sammenligne alder, altså en eksisterende sammenligningsmetode. Dette er en god praksis for å unngå feil.

#### Ordliste/Huskeliste 📘 

- `interface`: en **kontrakt** (metodesignaturer) som klasser kan love å følge (`implements`).
- “kode mot interface”: bruk **typen** (`List`, `Map`, `Comparator`) i variabler/parametre, så kan du bytte implementasjon uten å endre brukerkoden.
- `Comparable<T>`: et interface for **naturlig sortering** av objekter. Du implementerer `compareTo(T other)`.
- `compareTo(...)`: returnerer et tall der `(< 0)`, `== 0`, `> 0` sier om `this` er “mindre”, “lik” eller “større” enn `other`.
- naturlig orden: den “standard” sorteringen for typen (f.eks. `String` alfabetisk). Brukes når du bare sier `Collections.sort(liste)`.
- `Comparator<T>`: et interface for **alternativ sortering**. Du lager en comparator når du vil sortere på en annen måte enn naturlig orden.
- `compare(a, b)`: samme idé som `compareTo`, men ligger i comparatoren og kan sammenligne **to vilkårlige** objekter `a` og `b`.
- `Collections.sort(list)` / `list.sort(...)`: sorterer en liste. Uten comparator brukes `Comparable`; med comparator brukes den du sender inn.
- stabil sortering: elementer som “er like” i sorteringen beholder **innbyrdes rekkefølge** (nyttig når du sorterer flere ganger).
- konsistens / “kontrakt” for sammenligning: sammenligningen bør være **transitiv** og gi samme resultat hver gang, ellers kan sortering oppføre seg rart.
- `thenComparing(...)`: legg på “tie-breaker” hvis første nøkkel er lik (f.eks. først navn, så alder). Altså hvis to objekter er like på første sammenligningsregel, bruk en annen regel for å avgjøre rekkefølgen.


#### Vanlige misforståelser (og hvordan unngå dem) 🧨
* “compareTo/compare kan returnere hva som helst”: Nei, fortegnet må ha korrekt betydning (<0, 0, >0). 
* “Jeg kan bare trekke ints”: `a - b` kan overflowe; bruk heller `Integer.compare(a, b)` for heltall.
* “Hvorfor ikke alltid Comparator?”: Du kan, men Comparable er nyttig som en standard/naturlig orden, og mye kode forventer at en type har en slik “default”. 

## Lesestoff 📚
Skumm gjerne (du trenger ikke ta alt i detalj før forelesning):

1. [NTNU Wiki: Grensesnitt og oppførsel](https://www.ntnu.no/wiki/spaces/tdt4100/pages/65936813/Grensesnitt+og+oppf%C3%B8rsel)
2. [NTNU Wiki: Eksempelkode med comparator](https://www.ntnu.no/wiki/spaces/tdt4100/pages/70096332/Eksempelkode+for+sortering+med+PersonComparator)
3. [Interface](../../pensum/interface/index.md)

### Mini-selvsjekk ✅
Svar kort for deg selv:
1. Hva er hovedforskjellen på Comparable<T> og Comparator<T>? 
2. Hva betyr det at compareTo/compare returnerer negativ / null / positiv? 
3. Når er det smart å bruke Comparator i stedet for Comparable? 
4. Hva mener vi med at vi kan “plugge inn” en regel i en generell algoritme (som sortering)? 

## Mini-oppgaver (intro) 💻
Disse er ment som en **myk start** og valgfrie oppgaver på ukas tema. Bruk ca. **15–30 minutter**.

- [Oppgaver](oppgaver/oppgaver.md)
- [Fasit](oppgaver/fasit.md)

### Klar for uka 🚀
Hvis du kan forklare:
* hva et interface er (kontrakt) og hvordan det brukes (kode mot interface),
* og forskjellen på Comparable (naturlig orden) og Comparator (alternative ordninger),
* samt hvilke metoder de har og hva de returnerer,

…da har du et solid utgangspunkt for uke 7.
