[Forside](../../index.md) / [Forelesninger](../index.md) / [Uke 10](index.md)

# Uke 10 – Forberedelse
**Tema:** Delegering og Observatør-observert mønster

## Slik bruker du denne preflighten
- Bruk **45 minutter** før forelesning/øvingsforelesning.
- Målet er **oversikt**, en **mental modell**, og å bli klar til å lese/øve effektivt.
- Dette er ikke en full erstatning for forelesning/pensum, men en **go-to** for å komme i gang riktig.

## Læringsmål
Etter denne preflighten skal du i større grad kunne:

1. Forklare hva delegering er, og hvordan det kan brukes for å oppnå fleksibilitet og gjenbruk i kode.
2. Forstå og forklare observatør-observert mønsteret, og hvordan det muliggjør løst koblet kommunikasjon mellom objekter.
3. Identifisere situasjoner der delegering og observatør-observert mønsteret kan være nyttige designvalg i programvareutvikling.


## Hvordan dette bygger på forrige uke
I uke 9 så vi på lambda og Stream API, som er kraftige verktøy for å jobbe med samlinger og data. Vi så også på IO og unntakshåndtering, som er grunnleggende for å kunne lese og skrive data utenfor programmet vårt.

Denne uken skal vi se på helt andre konsepter, nemlig to designmønstre: delegering og observatør-observert. Disse mønstrene handler mer om hvordan vi strukturerer og organiserer koden vår for å oppnå fleksibilitet, gjenbruk og løst koblet design. Mens lambda og Stream API er kode-tekniske verktøy, er delegering og observatør-observert mer arkitektoniske mønstre som kan brukes i mange forskjellige sammenhenger. Så selv om temaene er forskjellige, bygger de alle på det grunnleggende objektorienterte prinsippet om å organisere kode i klasser og objekter, og hvordan disse kan samarbeide på en effektiv måte.

# Del 1: Delegering

## Hva er delegering?

Delegering er en teknikk der et objekt ikke gjør alt selv, men sender (delegerer) deler av jobben videre til et annet objekt. I stedet for at én klasse inneholder all logikk, fordeler vi ansvar: den **delegerende** tar imot forespørselen, mens **delegaten** gjør selve jobben.

### En analogi fra virkeligheten

Tenk på en **manager** og en **employee**. Manageren har ansvaret for å levere et prosjekt, men gjør ikke alt arbeidet selv. I stedet delegerer manageren oppgaver til spesialiserte ansatte. Den som ga manageren oppdraget trenger ikke vite hvem som faktisk utfører jobben, fra utsiden ser det uansett ut som om manageren ordner alt selv.

Dette er kjernen i delegeringsteknikken: den delegerende (manageren) tilbyr et sett metoder, men kaller videre til delegaten (den ansatte) for å utføre selve logikken.

### Delegering i kode

La oss se på et enkelt eksempel. Vi har en `Manager` som delegerer arbeid til en `Employee`:

```java
public class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String doWork(String task) {
        return name + " utfører: " + task;
    }
}
```

```java
public class Manager {
    private Employee employee;

    public Manager(Employee employee) {
        this.employee = employee;
    }

    public String handleTask(String task) {
        // Manageren delegerer til employee
        return employee.doWork(task);
    }
}
```

Her ser vi at `Manager` ikke gjør arbeidet selv, men heller kaller `employee.doWork(...)` og lar den ansatte utføre jobben. Fra utsiden ser det ut som om manageren håndterer alt via `handleTask`, men internt er det delegaten som gjør den faktiske jobben.

### Hvorfor er delegering nyttig?

Vi har egentlig allerede brukt delegering mye i faget uten å kalle det ved navn. Hver gang vi har hatt en `List<T>` inne i en klasse og laget metoder som kaller `list.add(...)`, `list.get(...)` eller `list.size()`, har vi delegert til listen. Tenk tilbake på `Person`-klassen som hadde en liste med barn:

```java
public int getChildCount() {
    return children.size();  // delegerer til listen
}

public void addChild(Person child) {
    children.add(child);     // delegerer til listen
}
```

Poenget er å kapsle inn det interne objektet. Brukeren av `Person` trenger ikke vite at barn er lagret i en `ArrayList`, de bruker bare `addChild()` og `getChildCount()`.

### Delegering med ulike delegater

En av de store fordelene med delegering er at vi kan bytte ut delegaten. Hvis `Manager` i stedet tar inn delegaten via et interface, kan vi enkelt bytte hvilken type ansatt som gjør jobben:

```java
public interface Worker {
    String doWork(String task);
}
```

```java
public class Manager {
    private Worker worker;

    public Manager(Worker worker) {
        this.worker = worker;
    }

    public String handleTask(String task) {
        return worker.doWork(task);
    }
}
```

Nå kan vi lage forskjellige typer `Worker`-implementasjoner (f.eks. `Developer`, `Designer`, `Tester`) og bestemme hvilken manageren bruker, uten å endre `Manager`-klassen. Et godt eksempel på at interface og delegering spiller bra sammen.

### Når bruker vi delegering?

- Når vi vil **kapsle inn** en intern datastruktur (som en liste) og kontrollere tilgang til den
- Når vi vil kunne **bytte ut** implementasjon uten å endre den ytre klassen
- Når vi vil **fordele ansvar** i stedet for å samle all logikk i én klasse
- Når vi vil **komponere** oppførsel fra flere spesialiserte objekter


# Del 2: Observatør-observert-mønsteret

## Hva er observatør-observert-mønsteret?

Observatør-observert er et designmønster som lar ett objekt (den **observerte**) automatisk varsle andre objekter (**observatørene**) når tilstanden sin endres. I stedet for at observatørene hele tiden spør "har noe skjedd?" (polling), sier den observerte selv ifra når noe endres.

### En analogi fra virkeligheten

Tenk på et nyhetsbrev. I stedet for å sjekke en nettside manuelt hver dag for å se om det har kommet noe nytt, kan du abonnere på et nyhetsbrev. Da får du automatisk en e-post når det er noe nytt. Du er **observatøren** (du vil vite om endringer), og nyhetsbrevet er den **observerte** (den som varsler).

Det fine er at den observerte ikke trenger å vite noe spesielt om hvem som lytter, den bare sier ifra til alle som har meldt interesse.

### Et eksempel: aksjeovervåking

La oss tenke oss et system der vi har en `Stock` (aksje) som har en pris, og en eller flere `StockListener`-objekter som vil vite når prisen endres. Aksjen (den observerte) holder en liste over lyttere (observatørene), og varsler dem hver gang prisen endres.

Først definerer vi et grensesnitt for observatørene, hva betyr det å "lytte" på en aksje?

```java
public interface StockListener {
    void priceChanged(Stock stock, double oldPrice, double newPrice);
}
```

Så lager vi `Stock`-klassen, som holder prisen og en liste med lyttere:

```java
public class Stock {
    private String ticker;
    private double price;
    private List<StockListener> listeners = new ArrayList<>();

    public Stock(String ticker, double price) {
        this.ticker = ticker;
        this.price = price;
    }

    public void addListener(StockListener listener) {
        listeners.add(listener);
    }

    public void removeListener(StockListener listener) {
        listeners.remove(listener);
    }

    public void setPrice(double newPrice) {
        double oldPrice = this.price;
        this.price = newPrice;
        // Varsler alle lyttere om prisendringen
        for (StockListener listener : listeners) {
            listener.priceChanged(this, oldPrice, newPrice);
        }
    }

    public String getTicker() { return ticker; }
    public double getPrice() { return price; }
}
```

Legg merke til `setPrice`-metoden: den endrer prisen, og deretter går den gjennom alle registrerte lyttere og kaller `priceChanged(...)` på hver av dem. Dette er kjernen i mønsteret, hvor den observerte sier selv ifra.

Nå kan vi lage en konkret lytter:

```java
public class StockAlert implements StockListener {

    @Override
    public void priceChanged(Stock stock, double oldPrice, double newPrice) {
        if (newPrice > oldPrice) {
            System.out.println(stock.getTicker() + " steg fra " + oldPrice + " til " + newPrice);
        } else {
            System.out.println(stock.getTicker() + " falt fra " + oldPrice + " til " + newPrice);
        }
    }
}
```

### Hvorfor er dette nyttig?

Uten observatør-mønsteret ville `StockAlert` måttet kjenne til `Stock` og aktivt spørre hele tiden: "har prisen endret seg?". Med mønsteret er det den observerte som tar ansvar for å varsle, og observatøren lærer om endringer automatisk. Dette er et godt eksempel på løse koblinger: `Stock` trenger ikke vite noe om `StockAlert`-klassen spesifikt, den kjenner bare til `StockListener`-grensesnittet.

### Når bruker vi dette mønsteret?

- Når et objekt må **reagere på endringer** i et annet objekt uten å sjekke aktivt
- Når vi ønsker **løse koblinger**: den observerte trenger bare å vite om grensesnittet, ikke de konkrete observatørene
- Når **flere objekter** skal varsles om samme hendelse

## Ordliste/Huskeliste  (Uke 10)
- **delegering:** en teknikk der et objekt sender oppgaver videre til et internt objekt (delegaten) i stedet for å utføre all logikk selv.
- **delegerende:** objektet som mottar forespørselen og sender den videre til delegaten.
- **delegat:** objektet som faktisk utfører logikken på vegne av den delegerende.
- **designmønster:** en generell, repeterbar løsning på et vanlig forekommende problem i programvaredesign.
- **observatør:** et objekt som ønsker å bli varslet når et annet objekt endrer tilstand.
- **observert:** et objekt som holder en liste med observatører og varsler dem ved tilstandsendring.
- **lytter / listener:** annet ord for observatør, et objekt som "lytter" etter endringer.
- **løs kobling:** objekter som samarbeider via grensesnitt (interface), uten å kjenne hverandres konkrete klasser.


## Vanlige misforståelser (og hvordan unngå dem)
- **"Delegering betyr at klassen min ikke gjør noe selv"**: Ikke nødvendigvis. Den delegerende har fortsatt ansvar for å bestemme *hva* som skal gjøres og *når*, men overlater selve utførelsen til delegaten. I tillegg til at den delegerende kan ha arbeid den utfører selv. 
- **"Observatøren sjekker selv om noe har skjedd"**: Nei, det er den observerte som aktivt varsler observatørene. Observatøren venter passivt til den får beskjed.
- **"Den observerte må kjenne de konkrete observatør-klassene"**: Nei, den observerte kjenner bare til grensesnittet (f.eks. `StockListener`), ikke de konkrete implementasjonene. Det er nettopp dette som gir løs kobling.
- **"Vi har aldri brukt delegering før"**: Jo! Hver gang du har kapslet inn en `List` og laget metoder som `getChildCount()` som kaller `children.size()`, har du delegert til listen.



## Lesestoff
Skum gjerne (du trenger ikke ta alt i detalj før forelesning):
1. [Delegering](../../pensum/designmønstre/delegering.md)
2. [Observatør-observert](../../pensum/designmønstre/observer.md)


## Mini-selvsjekk
Svar kort for deg selv:
1. Hva er delegering, og hvordan kan det hjelpe oss å organisere kode bedre?
2. Hva er observatør-observert-mønsteret, og hvordan gjør det det mulig for objekter å kommunisere uten å være tett koblet?
3. Kan du tenke på en situasjon i et program du har skrevet eller brukt hvor delegering eller observatør-observert kunne vært nyttig?
4. Kan du tenke deg et program du har skrevet eller brukt hvor delegering faktisk har vært brukt, selv om du ikke tenkte på det som delegering?


## Mini-oppgaver (intro)
Disse er ment som en myk start og valgfrie oppgaver på ukas tema. Bruk ca. **15–30 minutter**.
1. [Oppgaver](oppgaver/oppgaver.md)
2. [Fasit](oppgaver/fasit.md)


## Klar for uka
Hvis du kan:
- Forklare hva delegering er, og hvordan det kan brukes for å oppnå fleksibilitet og gjenbruk i kode,
- Forstå og forklare observatør-observert mønsteret, og hvordan det muliggjør løst koblet kommunikasjon mellom objekter,
- Identifisere situasjoner der delegering og observatør-observert mønsteret kan være nyttige designvalg i programvareutvikling,

…da har du et solid utgangspunkt for uke 10.

