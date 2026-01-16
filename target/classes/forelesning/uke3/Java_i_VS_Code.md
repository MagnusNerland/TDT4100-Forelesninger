# Vanlige Java-filer og prosjekt

- **Når du skal jobbe med vanlige .java-filer (skrive og kjøre), så gjør du det i VSCode.**

Når vi skriver Java-kode i Jupyter notebooks, så er det en del ting som skjer "automatisk" for oss. Dette er nyttig for å utforske kode og for visse typer prosjekter, men vi må også lære oss å skrive "vanlig" Java-kode i `.java`-filer, og bruke et IDE som VS Code for å organisere og kjøre prosjektene våre.

## Eksempel på et enkelt Java-program

Se på klassene definert i mappene `src/main/java/forelesning/uke3/vanlig_java/` og `src/main/java/forelesning/uke3/arkmetaforen/` for å se eksempler på
det som beskrives i filen.

## Java-klasser

- Klasser er en grunnenhet i Java. All kode må høre til i en klasse.
- Et program som skal kunne kjøres, må minst en klasse, som inneholder en `main`-metode, deklarert som  `public static void main(String[] args)`

Main-metoden er inngangspunktet for programmet, og det er her programmet starter kjøringen. Det kan godt være flere 
klasser med main-metoder i et prosjekt, men bare én av dem blir inngangspunktet når programmet kjøres. De andre vil da fungere som vanlige `static`-metoder.
Slike ekstra statiske kan være nyttige for å teste funksjonalitet i klassen uten å måtte lage et eget testprogram.



## Synlighetsmodifikatorer

For å bedre forstå organsieringen av Java-kode i filer og mapper/pakker, må vi også vite om synlighetsmodifikatorene i Java.
`Synlighetsmodifikatorer` kontrollerer tilgangen ting metoder og felt i klasser (og flere ting vi kommer til senere) Disse er:

- `public`: Tilgjengelig fra alle andre klasser, uansett pakke.
- `private`: Kun tilgjengelig innenfor den samme klassen. 
- ingen modifikator: "package-private", tilgjengelig kun innenfor samme pakke.
- `protected`: Tilgjengelig innenfor samme pakke og av subklasser som kan ligge i andre pakker (via arv).

Den siste, `protected` skal vi ikke forholde oss til ennå. I tillegg kan klassen selv være `public` eller uten modifikator (package-private). En slik klasse kan kun brukes av andre klasser i *samme pakke*.

## Java-klasser organisert i filer og mapper

Vi definerer klasser i `.java`-filer. Slik vi har satt det opp for våre prosjekter (forelesning, ovinger),
skal alle .java-filene ligge i mapper som ligger under `src/main/java/`. Dette er en standard konvensjon i Java-prosjekter som bruker Maven som byggesystem. Mappe-strukturen hjelper med å organisere kildekoden på en måte som er lett å forstå og navigere i, spesielt i større prosjekter. Hvis du ikke følger dette, vil ikke Maven finne og kompilere koden din riktig.

Hvis klassen er `public`, må den ligge i en  `.java`-fil med samme filnavn som klassen.
For eksempel, en `public` klasse kalt `Person` må lagres i en fil som heter `Person.java`. Legg merke til at Java er sensitiv for store og små bokstaver, så `person.java` ville ikke fungere for `Person`. **Klassenavn skal alltid starte med stor bokstav etter Java-konvensjon.**

Klasser som ikke er public, dvs. *package-private*, trenger ikke ligge i en fil med samme navn som klassen. Det kan være flere slike klasser i samme fil.
Dette kan være hensiktsmessig hvis vi har 

- et mindre projekt med små klasser, eller
- hjelpeklasser for en annen klasse, og vi ønsker å holde dem samlet i samme fil, som ikke er ment å brukes andre steder.

## Pakker og synlighet

Mappene blir til `pakker` i Java, ved at vi deklarerer pakke-navnet øverst i alle .java-filene, f.eks.  `package forelesning.uke3.eksempel;`
Denne deklarasjonen må samsvare med mappestrukturen under `src/main/java/forelesning/uke3/eksempel/`.

Pakker hjelper med å organisere klasser i navngitte grupper, noe som gjør det lettere å håndtere større kodebaser og unngå *navnekonflikter*.

- Vi trenger ikke importere klasser fra samme pakke, vi har automatisk tilgang.
- Klasser fra andre pakker må importeres med `import`-setningen.

Pakker er koblet til synlighetsmodifikatorene på følgende måte:

- En klasse har tilgang til alle felt og metoder til en annen klasse i samme pakke,  som **ikke** er deklarert som `private`.

## Hva er static

I Java er `static` et nøkkelord som brukes til å definere *metoder* (funksjoner) eller *felt* (variabler) som tilhører klassen selv. (Vi skal senere se også at vi kan definere *lokale klasser* i en klasse. Disse kan også være static.) Dette betyr at du kan få tilgang til statiske medlemmer uten å opprette et objekt av klassen.  Objekter har ikke en egen kopi av statiske felt.

For eksempel, `main`-metoden er statisk fordi den må kunne kalles av Java-runtime uten å opprette en instans av klassen først.

Det betyr at static metoder er mer som vanlige funksjoner, og static felt er som globale variable i Python, men med en tydeligere tilknytning til klassen.
Statiske felt er det altså bare en kopi av, uavhengig av hvor mange objekter som er opprettet fra klassen. Dette er nyttig for å lagre informasjon som er felles for alle instanser av klassen.

### static i Jupyter notebooks

I Jupyter notebooks, når du skriver Java-kode i en celle (utenfor en klasse), så vil både variable og funksjoner automatisk oppføre seg som `static`, selv om vi ikke skriver deklarerer dem som static. Vi kunne ikke ha kjørt koden ellers, fordi Jupyter må kunne kalle metodene uten å opprette et objekt først.
