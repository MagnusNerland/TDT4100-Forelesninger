# Min plan for dagen

Dagens tema er arv, abstrakte klasser, kanskje litt Optional hvis vi rekker!
Pensum er godt beskrevet på wikien.
    - Les den
    - Se på lysarkene som ligger ved her
    - Jeg har lagt ved en del kode som eksemplifiserer disse

Jeg vil bruke tiden på å vise der hvor vi vil. Hva objektorientering kan gjøre

*- Vise Vithusa sin greie i pausen!*

## Så - hva er objektorientering?

La meg fortelle dere om litt gammel NTH-historie. Som strekker seg tilbake til 1991.
- For meg startet det i 1993
- Hundre spillere
- Titusenvis av rom
- Kamp, xp, utstyr, løse oppgaver, chat, alt mulig.
- Så - *tekstbasert WoW*.
- Alt dette ble skrevet i LPC - C men modda til å bli objektorientert.
- Men det artigste - den kjører fremdeles

- Logg inn, gå litt rundt og forklar hva det er
- Shop
  - men jeg er jo en wizard!
  - L
    - 'more -c'
    - Dere kan ikke LPC, men dere skjønner noe av det her.
    - inherit I_SHOP
    - vise promptet - det er som om jeg stod i et skall
    - cd /std, ls
    - utforske shop.c, room.c, object.c litt

Men jeg er jo en spiller - hva med meg?

- L (se at jeg står der)
  - I (se hva jeg har inni meg)
    - fortelle om dragen, KORT
    - more -c std/obj/player.c
      - Se at den peker til I_LIVING
      - Se at den har ting som passord og slikt
    - more -c /std/living.c, et par linjeskift
      - Se at her ligger penger og slikt.
    - who
    - finn en spiller med eq
    - L spiller
    - query et objekt i inv
      - forklare at hooks er mekanismen for å implementere observatør-observert, men *kraftig*

Hvis tid:
- ? children("/std/obj/player"), og så samme men ->query_name()

Nå kunne jeg løpt videre og funnet et monster, sloss mot det, men dere tar prinsippet:

- Alt er objekter
- Bak alle objekter ligger det et basisobjekt, slik også Java har
- I /std har en definert en del klasser som beskriver grunnprinsipper bak NOE som man kan bruke
  - Noen av disse kan brukes direkte, mens andre må det lages en utvidet versjon av.
  - Så kan disse brukes i spillet, med egen tilstand.

## Hvorfor viste jeg dette?

Målet var å ikke bare fortelle dere med ord og lysark, eller basal kode, hva objektorientering *er*, men vise det omtrent som en debugger. *Matrix*. Men også å vise hvordan man kan bygge opp noe basert på noe som eksisterer, tilpasse, utvide.

## Men la oss gjenskape dette i Java!

La oss begynne på bånn: La oss lage vårt eget Objekt!

## Jeg må kanskje rekke noe mer enn mud...

- Har dere vært igjennom likhet? (equals plugges rett inn i collection sine ting)
  - Hvordan la Player sjekke likhet
  - Kan Living implementere likhet?

- Liskovs substitusjonsprinsipp
  - Hvis *Living l = new Player("Jens")* virker så skal *Living l = new Monster("Ork")* også!
  - Men oppførselen trenger ikke være lik - det er fantisk liksom poenget.

- Jeg tror jeg har sagt nok om synlighet av metoder, men det er nyanser. Sjekk lysark/kode/øvinger/pensum

- Det er en del mer med arv, som getClass() - denne brukte vi i IO
