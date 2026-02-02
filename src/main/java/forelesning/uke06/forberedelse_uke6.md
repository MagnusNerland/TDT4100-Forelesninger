[Forside](../../index.md) / [Forelesninger](../index.md) / [Uke 6](index.md)

# Uke 6 – Forberedelse 🧭
**Tema:** Objektstrukturer, assosiasjoner (videre), intro til `interface` + en kort titt på Collections-rammeverket

## Slik bruker du denne preflighten ⏱️
- Bruk **45 minutter** før forelesning/øvingsforelesning.
- Målet er å gi deg **oversikt**, en **mental modell**, og gjøre deg klar til øvinga.
- Dette er ikke en full erstatning for forelesning/lesing, men en **go-to** for å komme i gang riktig.

## Læringsmål 🎯
Etter denne preflighten skal du i større grad kunne:

1. Forklare hva en **objektstruktur** er (et nettverk av objekter som peker på hverandre).
2. Skille mellom ulike typer assosiasjoner og kode de i Java:
   - ett felt (1–1),
   - en samling (1–mange),
   - samlinger på begge sider (mange–mange).
4. Forklare hva **referanseintegritet** betyr (konsistens i koblinger på begge sider).
5. Forklare hva et **interface** er, og hvorfor vi ofte “koder mot interface”.
6. Kjenne igjen når **Collections** (List/Set/Map) er riktig verktøy for multiplisiteter.

## Hvordan dette bygger på forrige uke 🧩
I uke 5 “zoom’et vi ut” og brukte **diagrammer** og **datamodellering** for å beskrive hvilke klasser som finnes, og hvordan de henger sammen med assosiasjoner.

I uke 6 “zoom’er vi inn” igjen:
- Hvordan representerer vi assosiasjoner **i kode** på en måte som er **robust**?
- Hvordan unngår vi at objektstrukturen blir inkonsistent når vi legger til / fjerner koblinger?
- Og hvordan kan `interface` og “collections” gjøre designet enklere å jobbe med? (Ofte er dette en helt nødvendig del av assosiasjonene våre)

> Kort sagt: Uke 6 handler om å gjøre objektstrukturen **praktisk og trygg** å programmere.

## Kjerneidéen: Objektstruktur + referanseintegritet 🕸️🧷
I praksis finnes objekter sjelden alene. Man ønsker gjerne at objekter refererer til hverandre, via assosiasjoner, slik vi så på i uke 5. Når programmet kjører, får vi da ofte en **objektstruktur**:
- `Student`-objekter som peker på `Course`-objekter
- `Library` som peker på `Book`-objekter
- `Order` som peker på `Customer` og `OrderLine`-objekter

Dette gir to viktige konsekvenser, som vi må ta hensyn til:

1. **Multiplisitet avgjør datastrukturen**
   - 1–1 ⇒ ett felt
   - 1–mange ⇒ en samling (typisk `List`/`Set`, som er del av Colletions-rammeverket vi skal titte på)
   - mange–mange ⇒ samlinger på begge sider (eller en “mellomklasse”)

2. **Toveis (bidireksjonelle) assosiasjoner krever referanseintegritet**
    - Dette høres komplekst ut, men idéen er simpel, og vi har allerede sett på det i uke 5. Hvis A peker på B, og B peker tilbake på A:
        - da må begge sider oppdateres i samme operasjon
   - Ellers får vi en “halv-kobling” (ulovlig tilstand for objektstrukturen). Dette bygger videre på det med lovlig tilstand som vi så på i uke 4: vi ønsker en innkapsling som sørger for gyldig tilstand. 

### En enkel “regelbok” 🔎
Når du legger til/fjerner koblinger, spør:
- **Hvem eier operasjonen?**: Hvilken klasse gir mening at har metoden for endrinv av tilstand? Det gir for eksempel ikke mening at et `Hund`-objekt selv skal kunne bytte eier, men heller at `Person`-objektet som eier skal kunne endre dette. 
- **Hvilken side er “kilden til sannhet”?**: Dette bygger på det samme, og her kommer skjønnsvurderinger inn i bildet. Hva slags objektstruktur gir mest mening?
- **Må begge sider oppdateres?**: Eller trenger vi bare oppdatere den ene siden av relasjonen ved endring? Igjen er det programmereren sitt ansvar å vurdere dette. 

> Dette er i praksis invarianter, bare på tvers av flere objekter. Vi har allerede sett på dette i uke 4, og lært prinsippene for å få det til på tvers av flere objekter i uke 5. 

## Assosiasjoner i kode: enveis vs toveis 🔗
Vi ser litt raskt på prinsippene for å kode de ulike typene assosiasjonene. 
### Unidireksjonell (enveis) ✅
Hvis én av klassene i assosiasjonen har en referanse eller samling til den/de andre, har vi en unidireksjonell assosiasjon. 

Fordeler:
- Det er enklere å implementere
- Det er mindre risiko for inkonsistens, altså det at ugyldige tilstander oppstår

Ulempe:
- Vi kan ikke navigere tilbake uten å søke “utenfra”

### Toveis (bidireksjonell) ⚠️
Her har begge klasser har referanse eller samling til hverandre.

Fordeler:
- Vi kan enkelt navigere begge veier

Ulemper:
- Det krever ofte mer kode, som kan være noe kompleks
- Vi må passe på **referanseintegritet** (altså at vi oppdaterer begge sider)

Men hva betyr egentlig **Referanseintegritet**? Referanseintegritet betyr at koblingen er konsistent i begge retninger. 

Eksempel (en toveis assosiasjon på 1–mange):
- Hvis vi har et `Foreleser`-objekt som kan peke på mange `Emne`-objekter, hvor vi har at `emner.contains(emne) == true` (kun eksempel på en metode klassen kunne hatt), så må vi ha at `emne.getForeleser() == foreleser` for det aktuelle `Emne`-objektet.

Hvis ikke: objektstrukturen sier to forskjellige ting samtidig → mangende referanseintegritet, og koblingen er inkosistent!

## Collections: hvorfor dukker dette opp nå? 🧺
Som nevnt, skal vi kort innom Collections-rammeverket til Java. Hvorfor det spør du kanskje, vel det er nettopp fordi vi ønsker å kunne representere at objekter har samlinger av andre objekter. Som for eksempel når ett `Foreleser`-objekt kan peke på mange `Emne`-objekter. Når multiplisiteten er flere, trenger vi en samling.

Collections-rammeverket er et nettverk av ulike måter å representere samlinger på, og det kan virke overveldende i starten, men her skal vi bare touche innom de viktigste typene. Selve strukturen på rammeverket kommer vi tilbake til. Pust med magen!

### Tre typer samling vi møter ofte:
- `List<T>`: veldig likt idéen med en liste i Python! Vi har rekkefølge, kan ha duplikater, og indekser. Den vanligste instansen av en liste er `ArrayList<T>`. Hva betyr det at det er en instans av `List<T>`? Det er ikke så viktig å forstå akkurat nå, men i prinsippet betyr det at `ArrayList<T>` er en konkret implementasjon av `List<T>`. Altså: en `ArrayList<T>` er en `List<T>`, og kan brukes overalt der Java forventer en `List<T>`, men forskjellen er bare at `List<T>` beskriver hva du kan gjøre (metoder), mens `ArrayList<T>` er en bestemt måte å gjøre det på (hvordan det lagres internt).
- `Set<T>`: likt idéen med et set eller en mengde i Python. Vi har ingen duplikater. Den vanligste instansen er `HashSet`.
- `Map<K,V>`: kan minne om et dictionary i Python. Vi har oppslag via nøkkel,, og en typisk instans er `HashMap`. 

**Tommelregel (for uke 6):**
- “Flere ting i rekkefølge” ⇒ `List`
- “Flere ting, men ingen duplikater” ⇒ `Set`
- “Jeg vil slå opp via id/kode” ⇒ `Map` (f.eks. emnekode → emne)

> Vi ønsker at dere “smaker” litt på dette nå, fordi vi skal bruke det mye videre. Denne uken er ikke den totalte forståelsen sentral, men heller at dere er i stand til å bruke det i kode. 

## Intro til interface: “kode mot grensesnitt” 🎛️
Vi skal også introdusere et nytt konsept denne uken, nemlig **interface**. Interface oversettes til grensesnitt, og det er nettopp det det er: en beskrivelse av hvordan vi kan interagere med (her) objekter. Alle klasser har sitt eget grensesnitt, via de public metodene vi kan interagere med fra "utsiden". Men i Java kan vi også gjøre grensesnittet **eksplisitt** med `interface`. 

En fin analogi til interface er kontrakter. Vi beskriver de metodene vi ønsker at en klasse skal ha. På den måten kan vi sikre ønsket interaksjon med klassen. Dette høres kanskje litt gresk ut nå, men vi skal se på konkrete eksempler i forelesning denne uken, som forhåpentligvis gjør ting litt klarere. 

Hvorfor er `interface` nyttig?
- Vi kan spesifisere **hva** vi ønsker at er mulig å gjøre,
  uten å binde oss til **hvordan** det gjøres.
- Det gjør koden mer fleksibel og testbar.

### En mental modell 🧠
- `interface` = “kontrakt”: det beskriver hvilke metoder som finnes og hva de lover å gjøre
- `class implements interface` = “denne klassen lover å oppfylle kontrakten”: klasser implementerer interface, ettersom det ikke er klasser i seg selv. Da "forplikter" klassen seg til å implementere de metoder vi har spesifisert i interfacet.

Dette passer bra sammen med collections:
- Vi kan da bytte implementasjon senere uten å endre “brukerkoden”.

> Målet denne uka er ikke å bli ekspert på interface, men å skjønne hvorfor det finnes og hvordan det brukes. Interface er et helt sentralt konsept i OOP, og mye pensum bygger videre på det, slik at denne uka blir neppe siste gang vi toucher innom det!

#### Ordliste 📘
- objektstruktur: nettverk av objekter som peker på hverandre under kjøring.
- assosiasjon: kobling/relasjon mellom objekter (representert som felt eller samling).
- multiplisitet: hvor mange koblinger som er lov/forventet (1, 0..*, 1..* osv.).
- navigerbarhet: hvem kan finne hvem (enveis/toveis).
- unidireksjonell: enveis assosiasjon (A kjenner B, men ikke motsatt).
- bidireksjonell: toveis assosiasjon (A kjenner B og B kjenner A).
- referanseintegritet: konsistens i koblinger i begge retninger i objektgrafen.
- collection: datastruktur for flere elementer (List/Set/Map).
- interface: eksplisitt grensesnitt/kontrakt for oppførsel.

#### Vanlige misforståelser (og hvordan unngå dem) 🧨
- “Toveis er alltid best”: ofte er **enveis** nok og mye enklere.
- “Jeg kan bare oppdatere én side”: i toveis må du oppdatere **begge** sider, ellers får du inkonsistens.
- “Returner alltid lista direkte”: da kan andre endre intern tilstand. Returner ofte **kopi**.
- “List vs Set er det samme”: de har ulike regler (duplikater/rekkefølge).
- “Interface er bare ekstra komplisering”: det gir fleksibilitet, og vi kan programmere mot kontrakt, ikke implementasjon.

## Lesestoff 📚
Skumm gjerne (du trenger ikke ta alt i detalj før forelesning):

1. [Objekstrukturer](../../pensum/objektstrukturer.md), og mer på [NTNU wiki: Objektstrukturer](https://www.ntnu.no/wiki/spaces/tdt4100/pages/65936806/Objektstrukturer)
2. [NTNU Wiki: Grensesnitt og oppførsel](https://www.ntnu.no/wiki/spaces/tdt4100/pages/65936813/Grensesnitt+og+oppf%C3%B8rsel)

## Mini-selvsjekk ✅
Svar kort for deg selv:

1. Hva er forskjellen på **enveis** og **toveis** assosiasjon?
2. Hva betyr **referanseintegritet** i en toveis assosiasjon?
3. Når bruker du:
   - ett felt,
   - `List`,
   - `Set`,
   - `Map`
4. Hva er hovedideen med `interface` (med egne ord)?

## Mini-oppgaver (intro) 💻
Disse er ment som en **myk start** og valgfrie oppgaver på ukas tema. Bruk ca. **15–30 minutter**.

- [Oppgaver](oppgaver/oppgaver.md)
- [Fasit](oppgaver/fasit.md)

## Klar for uka 🚀
Hvis du kan forklare:
- hva som menes med objektstuktur,
- hvordan multiplisitet påvirker felter vs samlinger,
- hvorfor toveis assosiasjoner krever referanseintegritet,
- og hvorfor vi ofte koder mot `interface` i stedet for konkrete implementasjoner,

…da har du et solid utgangspunkt for uke 6!
