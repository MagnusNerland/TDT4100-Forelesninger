[Forside](../../index.md) / [Forelesninger](../index.md) / [Uke 8](index.md)
# Uke 8 – Forberedelse 🧭  
**Tema:** Funksjonelle grensesnitt, litt lambda, og litt `Iterator` / `Iterable`


## Slik bruker du denne preflighten ⏱️
- Bruk **45 minutter** før forelesning/øvingsforelesning.
- Målet er **oversikt**, en **mental modell**, og å bli klar til å lese/øve effektivt.
- Dette er ikke en full erstatning for forelesning/pensum, men en **go-to** for å komme i gang riktig.

## Læringsmål 🎯
Etter denne preflighten skal du i større grad kunne:

1. Forklare hva et **funksjonelt grensesnitt** er (et `interface` med **én** abstrakt metode).
2. Kjenne igjen de vanligste funksjonelle grensesnittene i Java (`Predicate`, `Function`, `Consumer`, `Supplier`, og “operator”-typene).
3. Forklare hva en **lambda** er: en *kort måte å lage en instans av et funksjonelt grensesnitt på*.
4. Bruke en mental modell for *hvorfor* dette er nyttig: vi kan “plugge inn” **regler** (logikk) i generell kode (sortering, filtrering, mapping).
5. Forklare overordnet hva en `Iterator` er, og hvorfor “iterator-teknikken” finnes (uniform iterasjon uavhengig av datastruktur).  
6. Kjenne (veldig overordnet) til hva `Iterable` gir deg: at du kan bruke **for-each** (`for (x : ...)`) på dine egne typer/objekter.

## Hvordan dette bygger på forrige uke 🧩
I uke 7 brukte vi `Comparable<T>` og `Comparator<T>` for å *plugge inn* en sammenligningsregel i en generell sorteringsfunksjon.  
I uke 8 generaliserer vi denne samme idéen:

- Sortering var bare ett eksempel på et “regel-innstikk”.
- Nå ser vi flere typer “regler” (predikat, transformasjon, handling, osv.) som vi kan plugge inn i generell kode (filtrering, mapping, iterasjon, osv.).
- Og vi ser den praktiske Java 8-syntaksen for å lage slike regler: **lambda** og **metodereferanser**.


## Kjerneidéen: “plugge inn” oppførsel 🔌🧠
Tenk på dette som en design-teknikk:

- Vi har **generell kode** som går gjennom en samling av objekter og gjør noe "nyttig".
- Men *hva* som er "nyttig" vil variere med konteksten.
- Derfor lar vi brukeren sende inn en “regel” som et objekt: et **funksjonelt grensesnitt**.

Dette gjør at vi skiller **hva som skal gjøres** (regelen du plugger inn) fra **hvordan det gjøres** (iterasjonen/algoritmen), akkurat slik vi gjorde med `Comparable`/`Comparator` i uke 7. Vi bryr oss egentlig ikke om hvordan det gjøres (algoritme-messig), kun om hva som skal gjøres (regelen). 

`Comparator<T>` er et klassisk funksjonelt grensesnitt: vi har én metode (`compare`). Dette med én metode er helt sentralt. I uke 7 måtte vi ofte lage egne klasser eller støtteklasser. Denne uken skal vi se at vi kan bruke **lambda** for å lage slike “regel-objekter” på en mye mer elegant måte. Det er en av de største forbedringene i Java 8, og det åpner for mye mer fleksibilitet og gjenbruk. Det vil antakeligvis virke litt rart i starten, men dette er det verdt å investere tid i å forstå. Lambda-uttrykk er en veldig kraftig teknikk som brukes mye i moderne Java-kode.



## Funksjonelle grensesnitt: de viktigste typene ✅
La oss først ta hva et funksjonelt grensesnitt er. Det er et `interface` som har **én** abstrakt metode. Det betyr at det bare er én “regel” du kan plugge inn. Vi har flere slike i Java, og de brukes i mange forskjellige sammenhenger. Det er ikke noe magisk med dem, det er bare en konvensjon som gjør at Java kan bruke lambda-syntaksen for å lage instanser av disse interface-ene. Vi går gjennom de vanligste typene:

### `Predicate<T>` – *tester*
- **Metode:** `boolean test(T t)`
- **Bruk:** filtrering/søk (“skal vi ta med denne eller ikke?”)
- Input: et objekt `T`
- Output: `true`/`false` (skal være med eller ikke, det definerer vi med metoden `test`)

### `Consumer<T>` – bruker / gjør noe med
- **Metode:** `void accept(T t)`
- **Bruk:** “gjør noe” for hvert element (print, logg, oppdater, …)
- Input: et objekt `T`
- Output: ingenting (metoden er `void`, men kan heller brukes til å gjøre noe med `T` som en "sideeffekt")

### `Function<T, R>` – transformerer
- **Metode:** `R apply(T t)`
- **Bruk:** hente ut eller beregne en verdi fra et objekt (mapping)
- Input: et objekt `T`
- Output: et objekt `R` (kan være av en annen type, f.eks. `String` → `Integer`)

### `Supplier<T>` – produserer
- **Metode:** `T get()`
- **Bruk:** lage/gi en verdi uten input (factory, konstanter, tilfeldige tall)
- Input: ingen (metoden `get()` tar ingen parametere)
- Output: et objekt `T` (kan være en ny instans, en konstant, eller noe som genereres på farten)

### Operator-typene – regner / kombinerer
- `UnaryOperator<T>`: `T apply(T t)` (én input → én output)
- `BinaryOperator<T>`: `T apply(T a, T b)` (to input → én output)
- **Bruk:** i matematiske operatorer, kombinering/reduksjon, osv. Dette skal dere få bryne dere på i større grad på øvingen.

Det kan virke som om det er veldig mange forskjellige interface å huske på, men det er egentlig bare noen få “kategorier” (test, bruk, transformasjon, produksjon, operator), og de har veldig tydelige formål. Det viktigste er å forstå konseptet med at disse er “regler” du kan plugge inn i generell kode for å gjøre den mer fleksibel og gjenbrukbar.

## Lambda: kortsyntaks for “lag en instans” 🧠✍️
Nå skal vi se på hvordan vi faktisk lager disse “regel-objektene” i praksis. Som nevnt tidligere kan syntaksen virke veldig ulik det vi har gått gjennom i faget til nå, men vi skal bruke både denne og neste uke på flere eksempler. Vi går raskt inn på det nå.

I “klassisk Java” måtte vi ofte skrive:
- en navngitt klasse som implementerer et interface, eller
- en anonym indre klasse.

Med lambda-uttrykk slipper vi dette, og kan vi skrive intensjonen rett der vi bruker den. Vi slipper å:
- navngi grensesnittet, siden det kan utledes fra typen som forventes
- navngi metoden, siden det kan utledes fra grensesnittet
- oppgi argument-typer, siden det kan utledes fra typen(e) som forventes

Vi tar for oss et raskt eksempel på hvordan vi ville sortert en `Person`-klasse på den tradisjonelle måten (anonym klasse):

```java
persons.sort(new Comparator<Person>() {
    @Override
    public int compare(Person a, Person b) {
        return a.getName().compareTo(b.getName());
    }
});
System.out.println(persons);
```

Og hvordan vi kan gjøre akkurat det samme med lambda:

```java
persons.sort((a, b) -> a.getName().compareTo(b.getName()));
System.out.println(persons);
```

Dette er kun den minste smakebit på lambda-syntaksen. Vi kommer til å se på flere eksempler og variasjoner i forelesning og øving. Det viktigste er å forstå at lambda er en måte å lage en instans av et funksjonelt grensesnitt på, og at det gjør koden mye mer kompakt og lesbar når du bare vil “plugge inn” en regel.

## Metodereferanser: hvis vi allerede har en passende metode 🎯

Nå beveger vi oss litt ut på dypt vann, men vi skal touche innom en idé som er veldig kul: **metodereferanser**. Dette er en enda kortere måte å lage en instans av et funksjonelt grensesnitt på, men det krever at du allerede har en metode som matcher signaturen du trenger. Hvis det er tilfelle, kan du bruke en metodereferanse i stedet for en lambda. Det ser slik ut:
- `Klasse::statiskMetode` (for statiske hjelpemetoder, som `Math::abs`)
- `Klasse::instansMetode` (for instansmetoder å hente verdier fra et vilkårlig objekt, som `Person::getAge`, brukes gjerne med map i *lambda-uttrykk*)
- `object::instansMetode` (for instansmetoder på et spesifikt objekt, som `Random random = new Random(42); random::nextInt`. Mer sjelden, men brukes)
- `Klasse::new` (for konstruktører, som `ArrayList::new`)

Hva er dette, tenker du kanskje nå. Vi tar et konkret eksempel, slik at det blir litt mer håndgripelig. Vi skal som sagt touche mer innpå dette, både i F, ØF og på øving, dette er kun en forberedelse til alt stoff. 

Si at vi ønsker å transformere en liste av `String`-objekter til en liste av `Integer`-objekter. Da kunne vi brukt en `Function<String, Integer>` og skrevet en lambda som dette:

```java
Function<String, Integer> f = s -> Integer.parseInt(s)
```

Men siden `Integer.parseInt` allerede er en metode som tar en `String` og returnerer en `Integer`, kan vi bruke en metodereferanse i stedet:

```java
Function<String, Integer> f = Integer::parseInt;
```
Det kan virke overflødig i dette enkle eksemplet, men i mer komplekse situasjoner vil det gjøre koden mye mer lesbar og elegant.

## Iterator-teknikken (overordnet) 🔁
Nå bytter vi tema litt over til **iterasjon**. 

Når vi vil gå gjennom elementer, kan vi ofte bruke indeks (`i`) på lister/arrayer. Men ikke alle strukturer har:
- `get(i)`
- `size()`
- eller en “naturlig” indeks.

Derfor finnes `Iterator`: en uniform måte å iterere på uansett datastruktur. Vi velger selv hvilke regler som gjelder for iterasjonen. 

### Hva er en `Iterator`?
En iterator er et objekt som “gir deg neste element” i en sekvens:
- `hasNext()` → finnes det flere?
- `next()` → gi meg neste element og flytt “pekeren” ("pointer" til aktuelt element i datastrukturen) frem

Når og hvorfor bruker vi dette? Fordi mange datastrukturer (f.eks. trær, grafer, sett, køer) ikke har en enkel indeks-basert tilgang. Med en iterator kan vi skjule detaljene om hvordan vi går gjennom elementene, og bare fokusere på hva vi vil gjøre med hvert element. Vi skiller dermed mellom:
- **løkke-mekanikk** (hvordan vi går gjennom elementene, dette håndteres av iteratoren)
- **løkke-kroppen** (hva vi faktisk gjør med hvert element)

Dette gir mindre kobling mellom “kode som bruker samlingen” og “kode som implementerer samlingen”.

## `Iterable` (veldig overordnet) ♻️
`Iterable<T>` har i praksis én jobb: å tilby en `iterator()`. Det er et interface som indikerer at en klasse **kan** “itereres over”.

Hvis en klasse implementerer `Iterable<T>`, kan du bruke **for-each**-syntaksen:
- `for (Person p : persons) { ... }`  

Dette er “syntaks-sukker” for en while-løkke med iterator i bunn.

> **NB:** Pensum rundt `Iterable` er tonet veldig ned. Formålet er å kjenne til at det finnes, og at det gjør at du kan bruke for-each på dine egne typer/objekter. 

## Ordliste/Huskeliste 📘 (Uke 8)
- **funksjonelt grensesnitt:** et `interface` med én abstrakt metode (kan brukes med lambda).
- **lambda:** kortsyntaks for å lage en instans av et funksjonelt grensesnitt (en “regel”).
- **`Predicate<T>`:** “test” – returnerer `true/false` (filtrering/søk).
- **`Consumer<T>`:** “bruk” – gjør noe med `T` (typisk sideeffekt).
- **`Function<T, R>`:** “transformer” – gjør `T` om til `R` (mapping).
- **`Supplier<T>`:** “leverer” – gir `T` uten input (factory/konstant).
- **`UnaryOperator<T>` / `BinaryOperator<T>`:** operator-varianter av `Function` (regn/kombiner).
- **metodereferanse:** `Klasse::metode` / `objekt::metode` / `Klasse::new` (bruk eksisterende metode som “regel”).
- **`Iterator`:** objekt som går gjennom elementer med `hasNext()` og `next()`.
- **`Iterable`:** “noe du kan iterere over” – tilbyr `iterator()` slik at for-each fungerer.
- **for-each:** `for (x : samling)` – enklere iterasjonssyntaks (bruker iterator under panseret).


## Vanlige misforståelser (og hvordan unngå dem) 🧨
- **“Lambda = en funksjon”**: I Java er det en instans av et `interface` (et objekt), ikke en frittstående funksjon.
- **“Alle interface kan brukes med lambda”**: Nei, kun funksjonelle interface (én abstrakt metode).
- **“Iterator er bare for lister”**: Nei, poenget er nettopp at det funker for mange typer strukturer.

## Lesestoff 📚
Skumm gjerne (du trenger ikke ta alt i detalj før forelesning):
- [Funksjonelle grensesnitt og lambda](../../pensum/interface/funksjonelle.md)
- [Iterator og Iterable](../../pensum/interface/iterator.md)

## Mini-selvsjekk ✅
Svar kort for deg selv:
1. Hva betyr “funksjonelt grensesnitt”, og hvorfor passer det med lambda?
2. Når bruker du `Predicate` vs `Function` vs `Consumer`?
3. Hva er forskjellen på “navngitt klasse”, “anonym indre klasse”, og “lambda” i praksis?
4. Hva gjør `hasNext()` og `next()`?
5. Hvorfor kan for-each (`for (Person p : persons)`) være nyttig, selv om det “bare er syntaks”?


## Mini-oppgaver (intro) 💻
Disse er ment som en myk start og valgfrie oppgaver på ukas tema. Bruk ca. **15–30 minutter**.
- [Oppgaver](oppgaver/oppgaver.md)
- [Fasit](oppgaver/fasit.md)


## Klar for uka 🚀
Hvis du kan forklare:
- hva et funksjonelt grensesnitt er (og hvordan lambda “lager en instans” av det),
- hva `Predicate`/`Function`/`Consumer`/`Supplier` grovt brukes til,
- og hva en iterator er (og hvorfor for-each fungerer),

…da har du et solid utgangspunkt for uke 8.

