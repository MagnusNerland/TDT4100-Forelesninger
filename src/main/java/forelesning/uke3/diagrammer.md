# UML diagrammer
Se [wiki-sidene](https://www.ntnu.no/wiki/spaces/tdt4100/pages/65938698/Diagrammer)

**NB! Du må kanskje logge inn på wikien med din NTNU-bruker for at diagrammene skal vises. Usikker på om det er en bug eller en feature.**

I objektorientert programmering er det vanlig å bruke ulike typer diagrammer for å representere strukturen og oppførselen til systemet. De mest brukte diagramtypene inkluderer klassediagrammer, objekt-diagrammer og sekvensdiagrammer. Vi skal også se på en ikke-standard UML type som heter *objekttilstandsdiagram*.

NB! Dere trenger ikke å lære verktøy for å tegne disse diagrammene på noen fancy måte. Det kan være lurt å tegne for hånd, det er raskt og fungerer godt for læring.

### Klassediagram
Statiske strukturer i et program er ting som ikke endrer seg i løpet av kjøringen av programmet. Dette inkluderer klasser, deres attributter (felt), metoder, og *relasjoner mellom klasser*.

Les mer om dette på [wiki: klassediagram](https://www.ntnu.no/wiki/spaces/tdt4100/pages/69239470/Klassediagrammer)

Her er et enkelt eksempel på et klassediagram for en `Person`-klasse som svarer til Person-klassen vi har sett på tidligere, men i tillegg en Partner-egenskap.

```mermaid
classDiagram
    class Person {
        - String navn
        - int alder
        - Person partner
        + Person(String navn, int alder)
        + String getNavn()
        + int getAlder()
        + void setPartner(Person partner)
    }
```

I dette diagrammet representerer `Person`-klassen med tre private felt (`navn`, `alder` og `Partner`), en konstruktør og tre offentlige metoder.

- + foran metoder og felt indikerer at de er offentlige (public).
- - foran metoder og felt indikerer at de er private (private).

Relasjonen mellom `Person`-klassen og `Partner`-feltet viser at en `Person` kan ha en annen `Person` som partner, noe som representerer en assosiasjon mellom to objekter av samme klasse.

#### Hvor detaljerte trenger et diagram å være?

I praksis kan klassediagrammer bli svært komplekse, spesielt i større systemer med mange klasser og relasjoner. Vi vil ofte bruke forenklede diagrammer som fokuserer på de viktigste aspektene ved klassene og deres relasjoner, spesielt i større systemer. Diagrammene er ment som hjelpemidler for å forstå og kommunisere designet av programmet. F.eks. kunne vi utelate metoder og felt som ikke er relevante for det vi ønsker å illustrere.

### Objekt-diagrammer

Se [wiki: Objektdiagrammer](https://www.ntnu.no/wiki/spaces/tdt4100/pages/65939222/Objektdiagrammer)
Objekt-diagrammer viser konkrete instanser (objekter) av klasser og deres tilstander på et gitt tidspunkt under programmets kjøring. De er nyttige for å illustrere hvordan objekter samhandler i et bestemt scenario.

Her er et eksempel på et objekt-diagram som viser to `Person`-objekter.
![objekt-diagram](image/diagrammer/objpersondiagram.png)

**NB! Legg merke til at vi ikke viser Partner-feltet som en variabel i diagrammet, men som en pil som representerer relasjonen mellom to Person-objekter.**

## Sekvensdiagrammer

Dynamiske prosesser i et program refererer til hvordan objekter samhandler med hverandre under kjøringen av programmet. Dette inkluderer faktiske objekter, interaksjon mellom objekter via metodekall, og endringer i objektets tilstand over tid.

For å representere dynamiske prosesser, brukes ofte [wiki: sekvensdiagrammer](https://www.ntnu.no/wiki/spaces/tdt4100/pages/67469759/Sekvensdiagrammer). Disse diagrammene viser hvordan objekter kommuniserer med hverandre gjennom metodekall over tid.

Her er et eksempel på et sekvensdiagram som viser interaksjonen mellom objekter i et enkelt scenario der en kunde setter inn penger på en bank-konto:

![bankinnskudd](image/diagrammer/bankinnskudd.png)

I dette diagrammet representerer `Bruker` og `Bankkonto` objekter som kommuniserer gjennom metodekall. `Bruker` setter inn penger på `Bankkonto`, som oppdaterer sin saldo, og deretter henter `Bruker` saldoen fra `Bankkonto`.

Et litt mer komplisert eksempel hvor en bruker lånder en bok. Legg merke til at det er et eget objekt for `Library`, som håndterer kunderhenvendelse, og et `LoanSystem` som håndterer utlån av bøker. 

![låne bok diagram](image/diagrammer/laanebok.png)

**Oppgave:**
Lag et sekvendiagram som viser interaksjonen mellom to `Person`-objekter, A og B, hvor A setter B som sin partner, og kaller B sin setPartner med seg selv argument.


## Objekttilstandsdiagram

Et [wiki: objekttilstandsdiagram](https://www.ntnu.no/wiki/spaces/tdt4100/pages/65939329/Objekttilstandsdiagrammer) viser hvordan tilstanden til et objekt endres over tid som respons på hendelser eller metodekall. Dette er nyttig for å forstå livssyklusen til et objekt og hvordan det reagerer på forskjellige situasjoner.

Her er et eksempel på et objekttilstandsdiagram for en veldig enkel `Lysbryter`-klasse.
Legg merke til at det er *samme objekt* som er vist to ganger i forskjellige tilstander, og at pilene mellom tilstandene representerer hendelser (metodekall) som forårsaker tilstandsbytte.

![lysbryter](image/diagrammer/lysbryter_diagram.png)