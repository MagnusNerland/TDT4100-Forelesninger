[Forside](../../index.md) / [Forelesninger](../index.md) / [Uke 5](index.md)

# Uke 5 – Forberedelse 🧭
**Tema:** Datamodellering, assosiasjoner og diagrammer

## Slik bruker du denne preflighten ⏱️
- Bruk **30 minutter** før forelesning/øvingsforelesning.
- Målet er å gi deg **oversikt**, en **mental modell**, og gjøre deg klar til øvinga.
- Dette er ikke en full erstatning for forelesning/lesing, men det er en **go-to** for å komme i gang riktig.

## Læringsmål 🎯
Preflightens formål er å gi en følelse av hva ukas pensum kommer til å omhandle, samt gi noen knagger å feste kunnskap på. Etter denne preflighten skal du i større grad kunne:

1. Forklare hva som menes med **datamodellering** (å beskrive domenet før vi koder).
2. Forklare hva en **assosiasjon** er, og hvilke spørsmål vi må avklare (multiplisitet, retning/navigerbarhet, roller).
3. Kjenne igjen og grovt tolke de mest relevante diagramtypene:
    - **Objektdiagram** (konkret "snapshot" av objekter)
    - **Objekttilstandsdiagram** (tilstandsmaskin for et objekt)
    - **Klassediagram** (struktur i koden)
    - **Sekvensdiagram** (samspill/kall ved kjøring)

## Hvordan dette bygger på forrige uke 🧩 
I forrige uke jobbet vi med innkapsling, tilstand og validering. Det handlet i stor grad om hvordan vi sikrer gyldig tilstand for objekter ved å innkapsle dem slik at endringer kun skjer via metoder med riktig validering. Vi så også på et blibliotek-system med noen få klasser.

Denne uka bygger vi videre på forrige uke. Vi skal utforske mer systematisk hvordan objekter kan samhandle med andre objekter, samt hvordan det kan oppstå assosiasjoner (relasjoner) mellom objekter. For at samhandlingen skal være "gyldig" bruker vi prinsippene om innskapsling og validering vi lærte forrige uke. 

For å kunne kode assosiasjonene bruker vi diagrammer for å først fremstille dem. Vi får oversikt uten å drukne i detaljer, både for å dokumentere hvordan noe er, og spesifisere hvordan vi vil at det skal bli. Vi "zoom'er vi ut" før vi zoom'er inn igjen: før vi koder mer funksjonalitet, lager vi en datamodell: hvilke begreper finnes i domenet, og hvordan henger de sammen?

> **Merk:** I Uke 6 skal vi gå behandler i mer detalj og mer mer komplekse eksempler.

## Kjerneidéen: Modellér domenet før du koder 🧠🗺️
En stor del av objektorientering er å representere fenomener fra virkeligheten (domenet) som **objekter**, og disse fenomenene er ofte knyttet sammen i et nettverk av **koblinger/relasjoner (assosiasjoner)**.

- Hvilke "ting" finnes? (kandidater til klasser)
- Hva kjennetegner dem? (attributter/tilstand)
- Hvordan henger de sammen? (assosiasjoner)
- Hvilke regler gjelder? (f.eks. hvor mange koblinger som er lov)

Dette gjør det lettere å skrive kode senere, fordi modellvalgene styrer:
- hvilke felt som trengs (enkeltverdi vs liste/map),
- hvilke metoder vi må ha,
- og hvor vi trenger innkapsling/validering for å holde data konsistent.

### Et nyttig spørsmål underveis 🔎
**"Fortjener dette sin egen klasse?"**  
Noen ganger er en ting bare et felt (`String`), andre ganger blir det riktig å gi det en egen klasse (fordi det har struktur, regler, oppførsel eller brukes mange steder). Dette er en klassisk vurdering i datamodellering.

## Assosiasjoner: hva må avklares? 🔗
Assosiasjoner er "koblinger" mellom objekter. Før vi koder dem, bør vi (minst) avklare tre ting:

1. Multiplisitet (hvor mange?)
    - 0..1, 1, 0..*, 1..*, osv.
2. Navigerbarhet/retning (hvem kjenner hvem?)
    - Skal begge objekter kunne finne hverandre, eller bare én vei?
3. Roller (hvilken "rolle" har koblingen i hver ende?)
    - Eksempel: foreleser vs emner, eier vs del-av

Assosiasjoner kan raskt bli komplekse, og det gjelder å holde tunga rett i munnen, slik at vi alltid sikrer gyldig tilstand og assosiering for alle objekter. Hvis vi f.eks. har et `Person`-objekt som har en eier assosiasjon til et `Hund`-objekt må vi sørge for at hvis `Hund`-objektet får en ny eier, så kan ikke lenger det originale `Person`-objektet eie `Hund`-objeketet. Altså, vi må sørge for konsistens på begge sider av assosiasjonen. 

> Dette blir hovedfokus i uke 6. I uke 5 er målet at du kjenner igjen begrepene og ser hvordan de påvirker koden.

## Diagrammer: hvorfor og hvilke? 📈
Diagrammer hjelper oss å forstå problemer og løsninger uten å ta med unødvendige detaljer, og brukes både til dokumentasjon og spesifikasjon.

I grove trekk skiller vi ofte mellom:
- Kjøretid (runtime): hva som skjer når programmet kjører  
  - *objektdiagram*, *objekttilstandsdiagram*, *sekvensdiagram*
- Konstruksjon (design/kode): hvordan koden er bygget opp  
  - *klassediagram*

### Objektdiagram (snapshot av objekter) 🧷
Et objektdiagram viser konkrete objekter (instanser), deres attributter/verdier og koblinger mellom dem. Typisk med id-er som `#1: Person`. Id-en er ikke en del av objektet, men heller et diagramteknisk hjelpemiddel. 

Bruk det til å svare på:
- "Hvordan ser dataene faktisk ut i et eksempel?"
- "Hvilke objekter finnes samtidig, og hvem peker på hvem?"


Eks. på objektdiagram:

<img src="images/objektdiagram.png" alt="Objektdiagram" width="600">

### Objekttilstandsdiagram (tilstandsmaskin for ett objekt) 🚦
Et objekttilstandsdiagram viser hvilke tilstander ett objekt kan være i, og hvordan det kan gå fra én tilstand til en annen når bestemte hendelser/metoder skjer. Tenk på det som en “regelbok” for lovlige overganger.

Bruk det til å svare på:
- "Hvilke tilstander kan dette objektet være i?"
- "Hvilke overganger er lov, og hva utløser dem (metoder/hendelser)?"
- "Når bør vi avvise en operasjon fordi den gir ulovlig overgang?"

Eksempel på objekttilstandsdiagram:

<img src="images/objekttilstandsdiagram.png" alt="Objekttilstandsdiagram" width="600">


### Klassediagram (struktur i koden) 🏗️
Et klassediagram viser klassenavn, attributter med type, og assosiasjoner med roller og multiplisitet, og generalisering/spesialisering (arv).

Bruk det til å svare på:
- "Hvilke klasser trenger vi?"
- "Hvilke felt/samlinger må hver klasse ha?"
- "Hvor er ansvaret i modellen?"

Eksempel på klassediagram:

<img src="images/klassediagram.png" alt="Klassediagram" width="600">

### Sekvensdiagram (samspill mellom objekter) 🕒
Et sekvensdiagram viser rekkefølgen på metodekall mellom objekter over tid (livslinjer + piler). Det viser altså hvordan vi tenker oss at to objekter skal samhandle, hvor vi presenterer metodekall i rekkefølge etter hvordan de typisk forekommer. 

Bruk det til å svare på:
- "Hvem kaller hvem?"
- "Hva er rekkefølgen på kall?"
- "Hvilke metoder mangler vi for å få flyten til å fungere?"

Eksempel på sekvensdiagram:

<img src="images/sekvensdiagram.png" alt="sekvensdiagram" width="600">

### Fra diagram → kode (intuisjon) 🧩
Vi bruker diagrammene våre til å strukturere kode. Assoiasjonspilene viser hvordan vi kan strukturere assosiasjonene i feltene til klassene vi bruker:
- 1 til 1: typisk ett felt (f.eks. `private Person partner;`)
- 1 til mange: typisk en samling (f.eks. `private List<Emne> emner;`)
- Mange til mange: ofte to samlinger (eller en egen mellom-klasse), og mer jobb for å holde konsistens

#### Ordliste 📘
Her er nøkkelord som går igjen i denne ukas pensum, samt en lynrask forklaring av hvert ord.

- datamodellering: å beskrive domenet som data/objekter + relasjoner før vi koder (for å få oversikt og riktige klasser).
- domene: problemområdet systemet skal dekke (f.eks. bibliotek, sosiale medier, filsystem).
- klasse / instans: klassen er "oppskriften"; instansen er et konkret objekt laget fra klassen (f.eks. `#1: Person`).
- assosiasjon: kobling/relasjon mellom objekter (ofte representert som felt eller samling i kode).
- kobling / link: en konkret forbindelse mellom to instanser i et objektdiagram.
- multiplisitet: hvor mange koblinger som er lov/forventet.
- navigerbarhet: retningen på assosiasjonen: hvem kan finne hvem (enveis/toveis).
- rolle: navn på "enden" av en assosiasjon (hva heter koblingen fra hver side).
- objektdiagram: snapshot av instanser + attributter + koblinger.
- objekttilstandsdiagram: hvilke tilstander kan et objekt være i + hvordan endres tilstandene?
- klassediagram: oversikt over klasser, attributter og assosiasjoner (struktur i koden).
- sekvensdiagram: tidsrekkefølge av kall mellom objekter (runtime-samspill).

#### Vanlige misforståelser (og hvordan unngå dem) 🧨
- "Alt må være en egen klasse": noen ting er bare en `String`/`int`; lag egen klasse når det gir struktur, regler, oppførsel eller gjenbruk.
- "Assosiasjon = alltid toveis": toveis gir mer vedlikehold (begge sider må holdes konsistent). Vurder enveis først.
- "Jeg kan ignorere multiplisitet": multiplisitet avgjør om du trenger enkeltfelt eller samling, og påvirker validering.
- "Diagrammer er pynt": de er arbeidsverktøy for å forstå domenet og spesifisere struktur/samspill.
- "Klassediagram viser objekter": klassediagram = typer/struktur; objektdiagram = konkrete instanser/snapshot.

## Lesestoff 📚 
Før du setter i gang med ukas pensum for fullt kan du gjerne ta en titt på teorien som legges ved her. Disse sidene refereres også til senere (f.eks. i øving), men skumm gjerne for å styrke oversikten. Leseliste:

1. [NTNU Wiki: Diagrammer](https://www.ntnu.no/wiki/spaces/tdt4100/pages/65938698/Diagrammer)

## Mini-selvsjekk ✅
Svar kort for deg selv:

1. Hva betyr **datamodellering**, og hvorfor gjør vi det før vi koder?
2. Nevn 3 ting du typisk må avklare for en **assosiasjon**.
3. Når passer det best å bruke **objektdiagram** vs **klassediagram**?
4. Hva er en typisk kode-representasjon av:
    - 1–1 assosiasjon?
    - 1–mange assosiasjon?
5. Hvorfor kan toveis assosiasjoner være "dyrere" å implementere riktig enn enveis?
6. Hva prøver et **sekvensdiagram** å vise, med ett konkret eksempel?

## Mini-oppgaver (intro) 💻
Disse er ment som en **myk start** og valgfrie oppgaver på ukas tema. Bruk ca. **15–30 minutter**.  
Du kan gjøre dem på papir, i en scratch-fil, eller direkte i prosjektet ditt (egen mappe).

- [Oppgaver](oppgaver/oppgaver.md)
- [Fasit](oppgaver/fasit.md)



## Klar for uka 🚀
Nå har du forhåpentligvis en idé om hva ukas pensum omhandler. Hvis du kan forklare:
- hva datamodellering er og hvorfor vi gjør det før vi koder,
- hva en assosiasjon er (og hvilke "tre spørsmål" vi må svare på),
- og forskjellen på objektdiagram, klassediagram og sekvensdiagram,

…da har du et solid utgangspunkt for å takle denne ukas pensum og øving!