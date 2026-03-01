[Forside](../../index.md) / [Pensum](../index.md) / [Designmønstre](index.md)

# Delegeringsteknikken

**Innhold**

- [Delegeringsteknikken](#delegeringsteknikken)
- [Generell delegeringsteknikk](#generell-delegeringsteknikk)
  - [Eksempel: java.io](#eksempel-javaio)
- [Delegering og interface](#delegering-og-interface)
  - [Eksempel: Logger](#eksempel-logger)

---

Delegering er en teknikk hvor et objekt tilbyr et sett metoder og bruker et internt objekt til å utføre logikken, dvs. delegerer oppgaven til det interne objektet.
Delegering i det virkelige liv handler om at én person kan ta ansvar for å utføre noe for en oppdragsgiver, men overlater til den annen (delegaten) å gjøre selve jobben uten at dette (nødvendigvis) synliggjøres for oppdragsgiveren. Den som delegerer (den delegerende) får evner til å utføre oppgaver, basert på delegatens evner og ens myndighet over denne. Denne rollefordelingen er også nyttig innen objektorientering: et objekt benytter seg av et annet for å utføre en del av en tjeneste.

En typisk bruk av delegering er for å realisere en 1-n-assosiasjon, som er kapslet inn med metoder for å lese antall elementer, hente ut et bestemt element basert på indeks og legge til og fjerne elementer. Ta Person-klassen som eksempel:

<table style="max-width: 860px;" markdown="1">
<tr>
<td width="60%" style="vertical-align: top;" markdown="1">

```java
public class Person {

    private String name;
    private int age;
    private List<Person> children = new ArrayList<>();

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getChildCount() {
        return children.size();
    }

    public Person getChild(int i) {
        return children.get(i);
    }

    public void addChild(Person child) {
        children.add(child);
    }

    @Override
    public String toString() {
        return String.format("%s (%d)", name, age);
    }
}
```

</td>
<td width="40%" style="vertical-align: top; text-align: center;" markdown="1">

![Figur 1: Delegering av logikk til en intern liste](../figurer/designmonstre/person.png)

I dette eksemplet har Person-klassen en 1-n-assosiasjon til seg selv, representert ved en liste over barn. Delegeringsteknikken brukes her for å kapsle inn logikken for å håndtere denne assosiasjonen. Person-klassen tilbyr metoder som `getChildCount()`, `getChild(int i)` og `addChild(Person child)`, som alle delegerer til den interne listen `children` for å utføre den faktiske logikken.

</td>
</tr>
</table>

I dette tilfellet er det faktum at en bruker delegering ikke på noen måte synlig utenifra, fordi det ArrayList-objektet opprettes internt i klassen og det gis ingen direkte tilgangen til det, siden det jo er kapslet inn. Men i mange tilfeller er litt av poenget at en utenifra kan styre hvilket objekt det delegeres til og dermed påvirke totaloppførselen. Dette illustreres av følgende eksempel.

## Generell delegeringsteknikk

Generelt kan man si at det er to objekter involvert i delegering: den delegerende og delegaten. Den delegerende har ansvar for å utføre en oppgave, men overlater til delegaten å utføre selve logikken. Den delegerende har myndighet over delegaten, og kan dermed bestemme hvilken delegat som skal brukes for å utføre oppgaven. Delegerende har et sett med metoder `m1()..mN()` som noenlunde tilsvarer de metodene delegaten har. Kall på en metode `m1()` i den delegerende vil da resultere i at delegaten utfører sin `m1()`-metode, og så videre for de andre metodene. Dette kan illustreres slik:

![Sekvensdiagram delegerende-delegat](../figurer/designmonstre/delegerende-delegat.png)

### Eksempel: `java.io`

Java-biblioteket har flere eksempler på delegering, og et av de mest kjente er `java.io`-pakken. Alle klassene i denne bygger på en av klassene `InputStream`, `OutputStream`, `Reader` eller `Writer`. Disse klassene er abstrakte og definerer et sett med metoder for å lese og skrive data.

Mange av klassene delegerer til implementasjoner av disse, basert på riggingen av objektene med konstruktører:

- `new InputStreamReader(inputStream)` – ny `InputStreamReader` delegerer til `inputStream`
- `new BufferedReader(reader)` – ny `BufferedReader` delegerer til `reader`
- `new PrintWriter(writer)` – ny `PrintWriter` delegerer til `writer`
- ...

Kall til metoder som `read`/`readln`, `write` og `print`/`println` delegerer til det indre objektet sine metoder.

## Delegering og interface

Metodene `m1()..mN()` er ofte deklarert i et interface som både den delegerende og delegaten implementerer. Dette gjør det mulig for den delegerende å delegere til forskjellige implementasjoner av dette interfacet, og dermed endre oppførselen dynamisk.

![Flere delegater](../figurer/designmonstre/flere-delegater.png)

### Eksempel: Logger
Målet med dette eksempelet er å vise hvordan ett objekt (metalogger) bruker ulike implementasjoner av det samme interfacet til å utføre ulike ting. Det ekstra spennende er at MetaLogger *selv* implementerer det samme interfacet som objektene den bruker til å gjøre jobben for seg. 

Logging brukes for å registrere informasjon om hva som skjer i et program, for eksempel for feilsøking eller overvåking.

Det finnes mange rammeverk for logging med noenlunde samme funksjonalitet:

- Registrering av diverse info om kilden: klasse, tidspunkt, osv.
- Meldinger med ulik alvorlighetsgrad: `fatal`, `error`, `warning` og `info`
- Ulike måter å rapportere på: til fil, meldingspanel, RSS, Twitter, osv.
- Regler for hvilke meldinger som skal havne hvor, f.eks. forkaste `info`, lagre `warning` til fil, sende `error` til admin og `fatal` til brannvesenet

Såkalte meta-loggere lar deg programmere mot ett rammeverk, men delegere til ett eller flere andre rammeverk. Dette er et godt eksempel på delegeringsteknikken i praksis: meta-loggeren er den delegerende, mens de underliggende rammeverkene er delegatene.

![alt text](../figurer/designmonstre/logger.png)

Du vil finne kode *basert på* (men ikke helt likt) meta-eksempelet [her](./kode/delegering/MetaLogger.java) og de andre klassene som implementerer Interfacet [Logger](./kode/delegering/Logger.java). En viktig detalj å legge merke til her, som skiller dette eksempelet fra designmønsteret [observatør-observert](observer.md), det er at det er MetaLogger som bruker de enadre loggerne som verktøy - eksempelvis blir [FileLogger](./kode/delegering/FileLogger.java) fortalt hvor den skal skrive filen. Loggerne er altså mer passive, og blir fortalt hva de skal gjøre og når.