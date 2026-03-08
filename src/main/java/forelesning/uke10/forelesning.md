# Mål

I dag skal jeg gå igjennom tre ting:

- Unntak - oppsummere basisoppførsel, men det er videoer som forklarer ting også nå
- Designmønster - åffer - og et par viktige

## Unntak

Unntak er bygget opp på samme måte som i Python, bare med andre ord:

```java
        try {
            <...les fra en fil elns>
            <...gjør noe Annet>
        } catch (IOException e) {
            System.out.println("IOException: "+e.getMessage());
        } catch (OtherException e) {
            <utføres hvis OtherException utløses>
        }
        finally {
            <kjøres uansett om try fungerer eller noe utløser unntak>
            <stenge ressurser på en god måte>
        } 
```

I Java er det dog et lite problem - vi har to typer unntak: *checked* og *unchecked*. la oss ta en kikk på [Feil.java](./unntak/Feil.java) for å snoke på hva det består av.

En annen ting jeg også ønsker å si om unntak er å vise dere hvordan typer unntak er bygget opp. Til det henter vi opp [UnntaksHierarki.java](./unntak/Unntakshierarki.java).

### *Look before you leap* vs *Easier to Ask Forgiveness than Permission* 

Det siste jeg vil si er noe om [EAFP vs LBYL](https://realpython.com/python-lbyl-vs-eafp/):

- Skal man teste kode for å sjekke om noe feiler før man gjør noe, eller skal man fange opp unntak etterpå. Begge deler er teknisk mulig - men hva er best?

Her er det nok en del ulike tanker. Python er et språk som har lent seg mest mot LBYL - *anta at ting virker, håndter når det ikke gjør det*. Java derimot, det er et språk som støtter mye mer opp rundt å sjekke ting før man gjør noe - *vær eksplisitt, tenk på hva som kan skje av feil*. Dette fokuserer mer rundt eksplisitte kontrakter for klassers og metoders oppdrag. Unntak av typen *checked* gjør jo nettopp det, men også de statiske typesjekkene og metodesignaturene. At python har fått valgfri typedeklarasjon av parametre og returverdier viser jo hvordan også det språket lener seg litt mer mot EAFP enn før.

Det er det jeg kommer til å si om unntak i forelesning, men dere kommer til å se typisk bruk underveis.

## Designmønster

Det finnes et etablert sett av standard designmønster for å løse ulike problemstillinger innenfor objektorientert programmering, se for eksempel [Wikipedia](https://en.wikipedia.org/wiki/Software_design_pattern). Iterator er faktisk en av dem! 

## Delegering (og konseptene komposisjon og aggregering)

I én setning kan delegering oppsummeres som 

- **Et objekt får hjelp fra andre objekter**

Når du lager en klasse, og bruker en Collection internt for å løse oppførselen, da *delegerer* du ansvaret for å løse litt av din oppgave over til det interne objektet. Det er dermed en *sterk kobling* mellom ditt objekt og dette listeobjektet. Når ditt objekt dør, da dør også listen. Dette kalles også `komposisjon` - en *del-av-relasjon*. Et eksempel på en slik relasjon finner vi i [Person.java](./delegering/person/Person.java).

En annen, og kanskje mer spennende variasjon av delegering er `aggregering` - en *har-en-relasjon*. Dette betyr at hvis A har en B, så kan A og B leve uavhengig av hverandre. Disse objektene har en *svak kobling*. Jeg vil vise eksempel på dette når jeg går igjennom eksempler om observatør - disse bruker også delegering. Du kan også sjekke ut [logging-eksempelet](../../pensum/designmonstre/kode/delegering/) - errorLogger og warningLoggers er klare eksempler på at det arbeid settes ut til noe som defineres utenfra, og som potensielt kunne ha levd sine egne liv.

Det virkelig kule med `delegering via aggregering` er at vi kan bytte ut de ulike delene av objektet som gjør jobben under kjøring!

NB! Begrepene komposisjon og aggregering er ikke knyttet kun til delegering - de er ortogonale konsepter. Delegering kan fint bruke begge disse konseptene.

## Observatør-observert

Dette designmønsteret har som mål å skape en svært løs kobling mellom objektene. Objekt B ønsker å vite at objekt A har skiftet tilstand, men vi vil løse dette uten at objekt B ender i en 'er-en-del-av' eller 'har-en'-relasjon. Disse er separate ting.

Men la oss lage en relasjon mellom [Taylor](./forelesningskode/taylor/Taylor.java) og noen swifties!