# Uke 10 - Delegering og Observatør-observert mønster 
[Forside](../../index.md) / [Forelesninger](../index.md)

## Forberedelse

- Det viktigste å ha sett på før forelesning er å bruke litt tid på [Forberedelse til uke 10](forberedelse.md).

## Hva skjer i uke 10

Det er to konsepter som skal gås igjennom:

- Designmønster: (i lysark referert til som *standardteknikker*) Innenfor objektorientert programmering har det etterhvert blitt laget en rekke med typiske løsninger man bør/kan bruke i visse situasjoner. Disse kalles på engelsk for [*design patterns*](https://en.wikipedia.org/wiki/Design_Patterns). Vi skal gå igjennom et par av dem, *delegering* og *observatør-observert*.
- Unntak: Et litt dypere dykk ned i unntak, for eksempel å utløse unntak en har laget selv. Dette vises i hovedsak gjennom kodeeksempler og videoer (kommer), men se gjerne på eksemplene som er lagt ut og les [lysarkene](./tdt4100%20-%20uke10%20-%20unntak.pdf).

## Designmønstre

- [Delegering](../../pensum/designmonstre/delegering.md): Sette en du har lovet å gjøre ut til et annet objekt. Dette har du gjort allerede, men bare ikke brukt navnet. Hovedformålet med denne teknikken er at et objekt A kan la andre objekt gjøre en jobb for seg, men det er A som kontrollerer hva som skjer. Dette er en svært *tett kobling* mellom A og objektene den bruker.
- [Observatør-observert](../../pensum/designmonstre/observer.md): Denne er ny, utrolig artig, og varianter rundt denne løsningen er veldig mye brukt. Hovedformålet med denne teknikken er at objekt A kan informere andre objekter B, C og D om en hendelse. Hva B, C og D *gjør* med disse har A ikke noe med. En slik løsning er en veldig *løs kobling* mellom A og B, C og D.

## Forelesningsslides

- [Delegering](tdt4100%20-%20uke10%20-%20delegering.pdf)
- [Observatør-observert (fra 2025)](TDT4100%20-Observatør-observert-samspill%202025.pdf)
- [Unntak](./tdt4100%20-%20uke10%20-%20unntak.pdf) har blitt gått igjennom en del før, men jeg legger uansett med lysarkene og en del kode som kan studeres for å bli bedre kjent med hvordan disse brukes. Det vil også komme videoer som forklarer dette - så dermed vil vi ikke fokusere enormt med tid tid på dette på forelesning.

## Øvingsforelesning

- Slides kommer nærmere forelesningen

## Videomateriale

- Kommer!

## Pensum/lesestoff

1. [Delegering](../../pensum/designmønstre/delegering.md)
2. [Observatør-observert](../../pensum/designmønstre/observer.md)

---
[← Uke 9](../uke-9/index.md) |
