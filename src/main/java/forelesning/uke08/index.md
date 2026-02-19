# Uke 8 - Funksjonelle grensesnitt, lambda og Iterator

TL;DR: Les igjennom [Forberedelse til uke 8](forberedelse.md) før forelesningen. Pensum finner du nederst. Jeg har lagt inn en del av det jeg gjorde i 2025 i en [undermappe](./i_fjor/), Dag Olav er syk og jeg må hoppe inn, da er det bedre å kjøre litt mitt eget løp. - Børge

## Hva skal vi gå igjennom
I forrige uke handlet det om 
- Interface: En klasse som implementerer denne må oppfylle en kontrakt for hva klassen kan gjøre.
- De spesielle funksjonelle interfacene *Comparator* og *Comparable*.
    - En klasse som implementerer `Comparable<T>` er i stand til å sammenlikne objekter av klassen T, slik at det kan brukes i for eksempel sortering. Dette vil da støtte <List/Collection> sin *.sort(<comparator>)*-metode som krever en parameter som nettopp implementerer denne!
    - En klasse som implementerer `Comparator<T>` er i stand til å sammenlikne seg selv med et annet objekt av typen T. Eksempelvis kan et objekt av klassen Bok sammenlikne seg med et annet Bok-objekt, for eksmepel hvis forfatter, tittel og årstall er likt. Eller kanskje helst ISBN-nummeret, da. 


 Formålet med denne uken er å repetere, samt bygge videre på forrige ukes arbeid. Vi vil se raskt på interfacet *Iterator*, og så snakke mer om *funksjonelle interface* (Comparator/Comparable/Iterator er nettopp slike). Toppen av kransekaka blir å introdusere *lambda-uttrykk*. Det er snacks, og når en lærer seg å bruke en rekke med slike kan man slippe å lage intrikate for-løkker.

### Iterator/Iterable
- En klasse som implementerer `Iterable<T>` er i stand til å liste opp ett og ett element av typen T.
- Dette gjøres ved at du kan be den om å få sin `Iterator<T>`, som man så kan bruke til å snoke seg gjennom elementene.
- Dere vil også lære at det er nettopp bruken av dette som gjør at vi som oftest kan la være å bry oss om at disse engang finnes, og i stedet bruke slike ting som `for (Person p: personListe)`. 

### Funksjonelle interface og lambda-uttrykk
Dette ble vist i uke 7, men jeg vil faktisk gjenta en del fordi det er så viktig at konseptet sitter. 
- Jeg vil forklare hovedkonseptet ved FI, og at siden det er et krav om at slike interface bare inneholder én abstrakt metode (og bare det) så er det massevis av snarveier en kan gjøre. 
- Én snarvei er å bruke *anonyme, indre klasser* (som ser mer skremmende ut enn de er men er vanskelige å lese).
- Dette leder oss rett inn i *lambda-uttrykk*. Disse er rett og slett en ekstremt forkortet måte å skrive aaaaakkurat det samme. Sparer tid, plass, og er lettere å lese.

Jeg kommer stort sett til å mekke kode i editoren. Jeg vil før forelesning legge til et par ekstra klasser som skal brukes i timen. Disse er i så fall bare et skjelett som inneholder basiskoden til klassene, som så utvides underveis. Da kan dere bli med! (Hvis dere har veldig lyst til å snikkikke så vil jeg bruke mesteparten av tiden på [PersonReg.java](./i_fjor/FI_lambda/person/PersonReg.java)).

## Forberedelse 🧭
Det er lurt å i det minste gå igjennom [Forberedelse til uke 8](forberedelse.md) før forelesning. Ikke nødvendigvis slik at man må forstå alt før man kommer, men å ha lest igjennom og testet ut litt på egehånd vil hjelpe med at ting faller på plass! 

## Øvingsforelesning

- Slides kommer nærmere forelesning.

## Pensum/lesestoff 📚
Vi har lagt selve pensum inn i en egen mappe (og kommer nok til å legge også tidligere ukes pensum inn her). 

1. [Funksjonelle grensesnitt og lambda](../../pensum/interface/funksjonelle.md)
2. [Iterator og Iterable](../../pensum/interface/iterator.md)
