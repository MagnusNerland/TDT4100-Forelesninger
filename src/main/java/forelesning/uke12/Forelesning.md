# Dagens tema:

- En rask introduksjon til JavaFX, med fokus på MVC
- Testing med JUnit
- Optional

## Testing med JUnit

Dette kommer jeg ikke til å beskrive langt her. Dere har møtt det før, og i øvingene. Ta en kikk på [lysarkene](./TDT4100%20-%20uke13%20-%20regler%20for%20oppførsel%20og%20testing.pdf) om det. 

### Hvor ligger testene

I Junit definerer vi testklasser i `.java`-filer. Slik vi har satt det opp for våre prosjekter (forelesning, ovinger),
skal alle <KlasseTest>.java-filene ligge i mapper som ligger i en struktur under `src/test/java/`, med undermapper som følger akkurat den sammen som prosjektklassene `src/main/java/`. Dette er en standard konvensjon i Java-prosjekter som bruker **Maven** som byggesystem. Mappe-strukturen hjelper med å organisere kildekoden på en måte som er lett å forstå og navigere i, spesielt i større prosjekter. Hvis du gjør dette riktig så vil testene dine dukke opp i VS Code, trykk på symbolet som likner på en Erlenmeyerkolbe.

Du vil finne tester for to ulike kodesnutter:
- Lysark side 20 har [denne](../../../../test/java/forelesning/uke12/counter/CounterTest.java) testklassen.
- Modellen som brukes i JavaFX (se under) har tre testklasser [her](../../../../test/java/forelesning/uke12/javafx/javafx_car/).

### JUnit5-testers struktur

Her er det lurt å hente opp [testene](../../../../test/java/forelesning/uke12/javafx/javafx_car/model/) til [modellen](./javafx/car/model/) som vi bruker i JavaFX-eksempelet.

- Man kan beskrive en grunntilstand som alle tester i klassen vil ha, med `@BeforeEach`.
- Man bør teste én og bare én ting per test (men gjerne flere varianter av samme konsept).
- Tester skal ha navn som klart forteller hva som testes.
- Tester må ofte bygges opp til en tilstand før det man egentlig ønsker å teste.
- Tester fungerer ved å kalle én eller annen `assert`
  - En assert kaller metoden som ønskes testet, og sammenlikner resultatet med det den får i retur.
- Man kan også teste at man får det unntaket man ønsker.

På eksamen kan det hende at dere møter noen tester som bruker et eget testrammeverk som heter Mockito. Det ble kort nevnt i uke 7. Når man `mocker` noe så betyr det at man *later som* om et objekt har en viss oppførsel. Hvorfor? Sett at A.java skal ha en viss oppførsel, og B.java kaller disse metodene. Hvordan kan du teste at B.java gjør det den skal *uten å* ha en fungerende A.java? Ved å fake den! For et par år siden la jeg ut en prøveeksamen som brukte Mockito, hvis du er interessert i å se hvordan det ser ut kan du ta en kikk [her](https://gitlab.stud.idi.ntnu.no/tdt4100/eksamener/v2024-testeksamen/-/blob/main/src/test/java/com/diablo/manufacturing/examples/part2/PCRUserTest.java?ref_type=heads).

## JavaFX med designmønsteret MVC

- Her kommer jeg til å vise en del lysark, faktisk, fordi de faktisk er veldig forklarende!

JavaFX er et bibliotek som brukes til å lage grafiske brukergrensesnitt. Det er kanskje ikke den kuleste, ei heller mest brukte, måten å lage GUI, men det er supert til å vise både objektorientering og MVC.


MVC står for *model-view-controller*. Det var kanskje ikke så mye enklere... men se for deg at du har laget et fullstendig system. Masse klasser som snakker sammen, og så har du en main-metode som gradvis bygger opp og manipulerer objektene. Så tenker du, *hadde det ikke vært mye kulere å lage et brukergrensesnitt der jeg kan manipulere systemet der og da, ved å skrive inn ulike ting eller trykke på noen knapper i et grafisk brukergrensesnitt?* Jepp - det hadde vært mye kulere! Men dersom en skal gjøre det på en smart måte, da er det viktig å ha en *løs kobling* mellom systemet du har laget (kall det fra nå **modellen**) og brukergrensesnittet. Designmønsteret MVC betyr at en deler alt opp i tre deler:

- **Model**: Dette er systemet som håndterer logikken, det som *gjør noe*. Denne bør idéelt sett ikke ane at det finnes noen av de to under. Alt den gjør er å håndtere kall fra en plass, og være tilfreds med det.
- **Controller**: Dette er koden som finnes for å *knytte model sammen med view*. Denne bør være så liten som mulig, og altså ikke inneholde mer logikk enn det som er nødvendig for å kjøre systemet. Hvis den blir for stor kan det være et tegn på at en heller burde utvidet modellen.
- **View**: Dette er koden som definerer det faktiske brukergrensesnittet. Denne er i JavaFX gjerne representert i en FXML-fil (men man kan også bygge den opp i Java-kode). Eksempelet viser FXML.

## Optional - En grei nok løsning på et kjipt problem.

Jeg skal holde forklaringen om Optional rimelig kort. De første lysarkene [her](./Null%20-%20The%20Billion%20Dollar%20mistake%20-%20and%20how%20to%20deal%20with%20it.pdf) sier det enkelt: *Det er kjipt at vi kan ha objekter med verdi `null`. Optional er en løsning på dette*. Ta en kikk på [Person.java](./Optional/person/Person.java). Der har jeg vist et typisk eksempel på hvordan man har en metode som skal returnere en Person, men denne personen *kan* være null også! Koden bør være rimelig forklarende.

Den beste måten jeg har for å tenkte når man skal bruke Optional og ikke kommer fra Vegard Hellem, som foreleste om nettopp dette:

- Aldri la en public metode kunne returnere null.
- Alle metoder som er public må returnere `Optional<T>` hvis resultatet kan være null, som `public Optional<Person> findFirstPerson(Predicate pred)`
- Hvis en public metode derimot potensielt er garantert å aldri returnere null, da kan den returnere en `T`, som `public Person getPerson()`.

Optional er ikke i noen øving, men det kommer rimelig sikkert en slik en på eksamen.
