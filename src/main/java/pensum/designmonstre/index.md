[Forside](../../index.md) / [Pensum](../index.md) / [Designmønstre](index.md)

# Designmønstre

**Innhold:**

* [Motivasjon](#motivasjon)
* [Designmønstre i pensum](#designmønstre-i-pensum)

## Motivasjon

Programmering handler ikke bare om å lære seg programmeringsspråk, men å designe og strukturere større sammenhengende systemer. For å bli dyktige utviklere må fokuset nå flyttes fra kun å skrive frittstående kode, til å designe og strukturere større systemer. Det krever en forståelse av designmønstre og riktig bruk av flere API-er.

I utvikling av programvare vil man ofte støte på de samme utfordringene gjentatte ganger. I stedet for å utvikle egne løsninger fra bunnen av hver gang, benytter erfarne utviklere seg av anerkjente designmønstre. Et designmønster er, per definisjon, en generell og repeterbar løsning på et vanlig forekommende problem i programvaredesign.

Å lære seg disse mønstrene har flere konkrete fordeler:

* **Dokumentert effektivitet:** Dette er gjenbrukbare løsninger som i praksis har vist seg å være både praktiske, effektive og pålitelige.
* **Struktur og vedlikeholdbarhet:** Ved å benytte kjente mønstre får koden en gjenkjennelig struktur. Dette gjør det betydelig enklere å lese, forstå og vedlikeholde systemet over tid.
* **Hensiktsmessig samhandling:** Designmønstre omhandler ofte såkalte samhandlingsmønstre, som gir et rammeverk for hvordan ulike deler av koden skal kommunisere på en forutsigbar måte.

## Designmønstre i pensum

Et sentralt formål med designmønstre er hensiktsmessig fordeling av logikk på flere objekter. Dette forhindrer at enkeltobjekter får for stort ansvar, og holder systemet oversiktlig. I dette faget møter dere de to designmønstre:

* [**Delegering (EN: Delegation):**](delegering.md) Innebærer at et objekt ikke utfører all logikk selv, men i stedet får hjelp fra andre, spesialiserte objekter til å utføre deler av oppgaven.
* [**Observatør-observert-mønsteret (EN: Observer Pattern):**](observer.md) Et velkjent samhandlingsmønster bestående av en "observatør" og en "observert". Dette brukes for å sikre at ett eller flere objekter automatisk oppdateres om hva et annet objekt gjør, for eksempel ved en tilstandsendring.
