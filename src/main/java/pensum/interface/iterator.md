[Forside](../../index.md) / [Pensum](../index.md) / [Grensesnitt](index.md)

# Iterator og Iterable
For-løkker (og andre måter å gå igjennom elementer i en mengde) kan være et herk å lage, spesielt hvis man må bruke plassering:
```
for (int i = 0; i < personer.length; i++) { // Dette kan skape problemer
    Person p = personer[i]; // Uthenting av én og en person
    <...>                   // Det vi ønsker å gjøre med personen
}
```
De første to linjene av koden over er egentlig delt opp i fire punkt: init, test, steg, og objekt, og implementasjonen er sterkt avhengig av hva man itererer over (Liste? Collection? Array?). Man ender ofte i *off-by-one*-feil der man ender opp med å prøve å hente ut et element som ikke finnes i lista. Essensen av Iterator og Iterable er å gjøre dette enklere, ved å la språket håndtere selve gjennomføringen av løkka (den håndterer kompleksiteten i første linje), mens ditt fokus er *selve løkkekroppen*:

```
for (Person p: personer) {  // Alle fire steg på en snerten måte, uten mulighet for feil.
    <...>                   // Det vi ønsker å gjøre
}
```
Hvordan kan man gjøre det så enkelt i Python da? Jo, fordi Python også har Iterator og Iterable. ITGK handlet om å lære å kjøre en bil. I dette faget roter dere inni motoren, og vil se hvordan dere kan gjøre tilpasninger av deres egen kode for å gjøre nytte av eksisterende løsninger som dette. Det er riktignok ikke fryktelig vanlig å lage klasser med egne iteratorer (i motsetning til Comparator/Comparable og andre funksjonelle interface), men det er uansett et konsept som det er viktig å forstå.


**Innhold:**

* [Innledning](#innledning)
* [Iterator-basert løkke](#iterator-basert-løkke)
* [java.util.Iterator-grensesnittet](#javautiliterator-grensesnittet)
* [Datakilder og Iterator-implementasjoner](#datakilder-og-iterator-implementasjoner)
* [java.lang.Iterable-grensesnittet](#javalangiterable-grensesnittet)
  * [Hvordan for-each-løkker fungerer](#hvordan-for-each-løkker-fungerer)
  * [Implementere Iterable i egne klasser](#implementere-iterable-i-egne-klasser)

## Innledning

`java.util.Iterator` og `java.lang.Iterable` er to grensesnitt som brukes i forbindelse med iterasjon, typisk å gå gjennom elementene i en samling objekter.

## Iterator-basert løkke

Mange objekter inneholder samlinger av elementer. Eksempelvis vil et Familie-objekt inneholde en samling av personer, mens et Bibliotek-objekt vil ha en samling av bøker. En iterator er et objekt som lar deg iterere, altså gå gjennom alle elementene til et annet objekt. (Når vi sier noe er en iterator, så mener vi egentlig at det er en instans av `Iterator`-grensesnittet.)

Iteratoren husker hvor langt en er kommet i rekken av elementer og underveis kan den:

1. Si om det er flere elementer igjen med `hasNext()`-metoden
2. Levere neste element og gå ett steg videre med `next()`-metoden

Logikken i en iterator-basert løkke blir som følger:

```java
// antar her at samlingen med elementer er String-objekter
Iterator<String> iterator = ...;
// så lenge det er flere elementer igjen
while (iterator.hasNext()) {
    // hent ut neste element og (implisitt) ta et steg videre
    String element = iterator.next();
    // gjør noe med elementet som element-variablen refererer til her
    ...
}
```

Her er det viktig å merke seg to ting:

1. Det er ikke lov til (det gjøres på egen risiko) å kalle `next()` uten først å ha sjekket om det er flere elementer med `hasNext()`.
2. Når en har gått gjennom alle elementene, er iteratoren brukt opp og kan ikke restartes.

Fordelen med en `Iterator` er at løkke-koden blir den samme uavhengig av hva slags data-kilde (altså objektet som holder på elementene) en har og hvordan den er implementert. Så lenge en har en `Iterator`-implementasjon som passer, så tar den seg av detaljene om hvordan:

1. Huske hvor langt en er kommet
2. Hente ut neste element

## java.util.Iterator-grensesnittet

`Iterator`-grensesnittet er som Collection-klassene, spesialisert til typen til elementene. En bruker altså ikke `Iterator` alene i deklarasjoner, men `Iterator<element-type>`, hvor `<element-type>` er den spesifikke typen objekter en itererer over, f.eks. `String`, `Person` eller `Card`.

`Iterator`-grensesnittet inneholder følgende tre metoder:

* **`boolean hasNext()`** - returnerer `true` hvis det er flere elementer igjen av sekvensen av elementer og `false` ellers. Denne metoden kan kalles mange ganger uten at det endrer hvor langt en er kommet.
* **`<type> next()`** - returnerer neste element i sekvensen og tar implisitt et steg videre. Returtypen er typen som `Iterator`-implementasjonen er spesialisert til. Denne metoden bør bare kalles dersom `hasNext()` returnerer `true`, hvis den kalles når `hasNext()` returnerer `false` vil den utløse `NoSuchElementException`.
* **`void remove()`** - fjerner det siste elementet som ble returnert av `next()` fra den underliggende data-kilden, dersom den støtter dette. Denne metoden er frivillig å implementere, og dersom den ikke er støttet så skal den utløse `UnsupportedOperationException`.

## Datakilder og Iterator-implementasjoner

I kode-eksemplet over er uttrykket som fremskaffer iteratoren utelatt, så hvor kommer så iteratorene fra? Siden det vanligvis er en tett kobling mellom implementasjonen av data-kilden og den tilhørende iteratoren, er det vanlig at det nettopp er datakilden som kan levere en iterator.

F.eks. har begge de to standard `List`-implementasjonene `ArrayList` og `LinkedList` en `iterator()`-metode som returnerer en `Iterator`-implementasjon for sine data. Iteratoren for en `ArrayList` vil være ulik iteratoren for en `LinkedList`, men oppførselen vil være den samme: Den lar deg gå gjennom elementene med `next()`, så lenge `hasNext()` returnerer `true`.

Faktisk er det å kunne levere en iterator så viktig for samlinger av objekter, at alle `Collection`-implementasjoner har en slik metode, og (siden `List` utvider `Collection`) dermed også alle `List`-implementasjoner. Dette betyr at alle `Collection`-objekter støtter iterator-basert iterasjon, slik at vi hver gang vi trenger å løpe gjennom elementene i en `Collection`, kan bruke en iterator.

## java.lang.Iterable-grensesnittet

Den vanlige måten å gå gjennom en liste med elementer er med en **for-each-løkke**, fordi den går gjennom hvert element i lista. Dette er egentlig spesial-syntaks for iterator-basert iterasjon, det er bare det at du aldri ser iteratoren.

```java
// For-each-løkke
for (String element : liste) {
    // gjør noe med element
    ...
}
```

Funksjonelt sett er for-each-løkka over ekvivalent med den Iterator-baserte løkka under:

```java
// Iterator-basert løkke
Iterator<String> iterator = liste.iterator();
while (iterator.hasNext()) {
    String element = iterator.next();
    // gjør noe med element
    ...
}
```

Det er egentlig en smaksak hvilken en bruker, men for-each-varianten er å foretrekke fordi den både er enklere å skrive og lese.

### Hvordan for-each-løkker fungerer

Hvis en tenker over det, så er det nettopp `iterator()`-metoden, som er nøkkelen til at for-each-løkka virker. Det holder at lista i kode-eksemplet har en slik metode, for at den skal kunne "omskrives" til koden som den tilsvarer. 

Denne koblingen mellom for-each-løkka og `iterator()`-metoden er ikke tilfeldig, og for å gjøre koblingen eksplisitt og mulig å utnytte for klasser utenfor Collection-rammeverket, så er `iterator()`-metoden definert i et eget grensesnitt ved navn `Iterable` (i `java.lang`-pakken, så en slipper egen import-setning). 

Det er altså fordi en `ArrayList` implementerer `Iterable` at en for-each-løkke med en `ArrayList` virker! Og `ArrayList` implementerer `Iterable` fordi den implementerer `List`, og `List` utvider `Collection` som utvider `Iterable`. Denne koblingen mellom `ArrayList` og `Iterable` er illustrert under med et klassediagram:

<svg xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" contentstyletype="text/css" data-diagram-type="CLASS" height="189px" preserveAspectRatio="none" style="width:528px;height:189px;background:#FFFFFF;" version="1.1" viewBox="0 0 528 189" width="528px" zoomAndPan="magnify"><defs></defs><g><!--class iterable--><g class="entity" data-entity="iterable" data-source-line="1" data-uid="ent0002" id="entity_iterable"><rect fill="#F1F1F1" height="64.2969" rx="2.5" ry="2.5" style="stroke:#181818;stroke-width:0.5;" width="163.9014" x="7" y="10"></rect><ellipse cx="52.0576" cy="26" fill="#B4A7E5" rx="11" ry="11" style="stroke:#181818;stroke-width:1;"></ellipse><path d="M47.9795,21.7656 L47.9795,19.6094 L55.3701,19.6094 L55.3701,21.7656 L52.9014,21.7656 L52.9014,29.8438 L55.3701,29.8438 L55.3701,32 L47.9795,32 L47.9795,29.8438 L50.4482,29.8438 L50.4482,21.7656 L47.9795,21.7656 Z " fill="#000000"></path><text fill="#000000" font-family="sans-serif" font-size="14" font-style="italic" lengthAdjust="spacing" textLength="53.9561" x="72.5576" y="30.8467">Iterable</text><rect fill="#FFFFFF" height="15.9688" style="stroke:#181818;stroke-width:1;stroke-dasharray:2,2;" width="9.3301" x="164.5713" y="7"></rect><text fill="#000000" font-family="sans-serif" font-size="12" font-style="italic" lengthAdjust="spacing" textLength="7.3301" x="165.5713" y="19.1387">T</text><line style="stroke:#181818;stroke-width:0.5;" x1="8" x2="169.9014" y1="42" y2="42"></line><line style="stroke:#181818;stroke-width:0.5;" x1="8" x2="169.9014" y1="50" y2="50"></line><text fill="#000000" font-family="sans-serif" font-size="14" lengthAdjust="spacing" textLength="151.9014" x="13" y="66.9951">Iterator&lt;T&gt; iterator()</text></g><!--class collection--><g class="entity" data-entity="collection" data-source-line="4" data-uid="ent0003" id="entity_collection"><rect fill="#F1F1F1" height="48" rx="2.5" ry="2.5" style="stroke:#181818;stroke-width:0.5;" width="112.5781" x="206.5" y="18"></rect><ellipse cx="221.5" cy="34" fill="#B4A7E5" rx="11" ry="11" style="stroke:#181818;stroke-width:1;"></ellipse><path d="M217.4219,29.7656 L217.4219,27.6094 L224.8125,27.6094 L224.8125,29.7656 L222.3438,29.7656 L222.3438,37.8438 L224.8125,37.8438 L224.8125,40 L217.4219,40 L217.4219,37.8438 L219.8906,37.8438 L219.8906,29.7656 L217.4219,29.7656 Z " fill="#000000"></path><text fill="#000000" font-family="sans-serif" font-size="14" font-style="italic" lengthAdjust="spacing" textLength="69.248" x="235.5" y="38.8467">Collection</text><rect fill="#FFFFFF" height="15.9688" style="stroke:#181818;stroke-width:1;stroke-dasharray:2,2;" width="9.3301" x="312.748" y="15"></rect><text fill="#000000" font-family="sans-serif" font-size="12" font-style="italic" lengthAdjust="spacing" textLength="7.3301" x="313.748" y="27.1387">T</text><line style="stroke:#181818;stroke-width:0.5;" x1="207.5" x2="318.0781" y1="50" y2="50"></line><line style="stroke:#181818;stroke-width:0.5;" x1="207.5" x2="318.0781" y1="58" y2="58"></line></g><!--class list--><g class="entity" data-entity="list" data-source-line="5" data-uid="ent0004" id="entity_list"><rect fill="#F1F1F1" height="48" rx="2.5" ry="2.5" style="stroke:#181818;stroke-width:0.5;" width="67.8027" x="355" y="18"></rect><ellipse cx="370" cy="34" fill="#B4A7E5" rx="11" ry="11" style="stroke:#181818;stroke-width:1;"></ellipse><path d="M365.9219,29.7656 L365.9219,27.6094 L373.3125,27.6094 L373.3125,29.7656 L370.8438,29.7656 L370.8438,37.8438 L373.3125,37.8438 L373.3125,40 L365.9219,40 L365.9219,37.8438 L368.3906,37.8438 L368.3906,29.7656 L365.9219,29.7656 Z " fill="#000000"></path><text fill="#000000" font-family="sans-serif" font-size="14" font-style="italic" lengthAdjust="spacing" textLength="24.4727" x="384" y="38.8467">List</text><rect fill="#FFFFFF" height="15.9688" style="stroke:#181818;stroke-width:1;stroke-dasharray:2,2;" width="9.3301" x="416.4727" y="15"></rect><text fill="#000000" font-family="sans-serif" font-size="12" font-style="italic" lengthAdjust="spacing" textLength="7.3301" x="417.4727" y="27.1387">T</text><line style="stroke:#181818;stroke-width:0.5;" x1="356" x2="421.8027" y1="50" y2="50"></line><line style="stroke:#181818;stroke-width:0.5;" x1="356" x2="421.8027" y1="58" y2="58"></line></g><!--class arraylist--><g class="entity" data-entity="arraylist" data-source-line="6" data-uid="ent0005" id="entity_arraylist"><rect fill="#F1F1F1" height="48" rx="2.5" ry="2.5" style="stroke:#181818;stroke-width:0.5;" width="105.7559" x="263" y="134"></rect><ellipse cx="278" cy="150" fill="#ADD1B2" rx="11" ry="11" style="stroke:#181818;stroke-width:1;"></ellipse><path d="M280.9688,155.6406 Q280.3906,155.9375 279.75,156.0781 Q279.1094,156.2344 278.4063,156.2344 Q275.9063,156.2344 274.5781,154.5938 Q273.2656,152.9375 273.2656,149.8125 Q273.2656,146.6875 274.5781,145.0313 Q275.9063,143.375 278.4063,143.375 Q279.1094,143.375 279.75,143.5313 Q280.4063,143.6875 280.9688,143.9844 L280.9688,146.7031 Q280.3438,146.125 279.75,145.8594 Q279.1563,145.5781 278.5313,145.5781 Q277.1875,145.5781 276.5,146.6563 Q275.8125,147.7188 275.8125,149.8125 Q275.8125,151.9063 276.5,152.9844 Q277.1875,154.0469 278.5313,154.0469 Q279.1563,154.0469 279.75,153.7813 Q280.3438,153.5 280.9688,152.9219 L280.9688,155.6406 Z " fill="#000000"></path><text fill="#000000" font-family="sans-serif" font-size="14" lengthAdjust="spacing" textLength="62.4258" x="292" y="154.8467">ArrayList</text><rect fill="#FFFFFF" height="15.9688" style="stroke:#181818;stroke-width:1;stroke-dasharray:2,2;" width="9.3301" x="362.4258" y="131"></rect><text fill="#000000" font-family="sans-serif" font-size="12" font-style="italic" lengthAdjust="spacing" textLength="7.3301" x="363.4258" y="143.1387">T</text><line style="stroke:#181818;stroke-width:0.5;" x1="264" x2="367.7559" y1="166" y2="166"></line><line style="stroke:#181818;stroke-width:0.5;" x1="264" x2="367.7559" y1="174" y2="174"></line></g><!--class linkedlist--><g class="entity" data-entity="linkedlist" data-source-line="7" data-uid="ent0006" id="entity_linkedlist"><rect fill="#F1F1F1" height="48" rx="2.5" ry="2.5" style="stroke:#181818;stroke-width:0.5;" width="113.9727" x="404" y="134"></rect><ellipse cx="419" cy="150" fill="#ADD1B2" rx="11" ry="11" style="stroke:#181818;stroke-width:1;"></ellipse><path d="M421.9688,155.6406 Q421.3906,155.9375 420.75,156.0781 Q420.1094,156.2344 419.4063,156.2344 Q416.9063,156.2344 415.5781,154.5938 Q414.2656,152.9375 414.2656,149.8125 Q414.2656,146.6875 415.5781,145.0313 Q416.9063,143.375 419.4063,143.375 Q420.1094,143.375 420.75,143.5313 Q421.4063,143.6875 421.9688,143.9844 L421.9688,146.7031 Q421.3438,146.125 420.75,145.8594 Q420.1563,145.5781 419.5313,145.5781 Q418.1875,145.5781 417.5,146.6563 Q416.8125,147.7188 416.8125,149.8125 Q416.8125,151.9063 417.5,152.9844 Q418.1875,154.0469 419.5313,154.0469 Q420.1563,154.0469 420.75,153.7813 Q421.3438,153.5 421.9688,152.9219 L421.9688,155.6406 Z " fill="#000000"></path><text fill="#000000" font-family="sans-serif" font-size="14" lengthAdjust="spacing" textLength="70.6426" x="433" y="154.8467">LinkedList</text><rect fill="#FFFFFF" height="15.9688" style="stroke:#181818;stroke-width:1;stroke-dasharray:2,2;" width="9.3301" x="511.6426" y="131"></rect><text fill="#000000" font-family="sans-serif" font-size="12" font-style="italic" lengthAdjust="spacing" textLength="7.3301" x="512.6426" y="143.1387">T</text><line style="stroke:#181818;stroke-width:0.5;" x1="405" x2="516.9727" y1="166" y2="166"></line><line style="stroke:#181818;stroke-width:0.5;" x1="405" x2="516.9727" y1="174" y2="174"></line></g><!--reverse link iterable to collection--><g class="link" data-entity-1="iterable" data-entity-2="collection" data-source-line="8" data-uid="lnk7" id="link_iterable_collection"><path codeline="8" d="M189.24,42 C200.95,42 194.66,42 206.37,42" fill="none" id="iterable-backto-collection" style="stroke:#181818;stroke-width:1;"></path><polygon fill="none" points="171.24,42,189.24,48,189.24,36,171.24,42" style="stroke:#181818;stroke-width:1;"></polygon></g><!--reverse link collection to list--><g class="link" data-entity-1="collection" data-entity-2="list" data-source-line="9" data-uid="lnk8" id="link_collection_list"><path codeline="9" d="M337.6,42 C349.35,42 343.1,42 354.84,42" fill="none" id="collection-backto-list" style="stroke:#181818;stroke-width:1;"></path><polygon fill="none" points="319.6,42,337.6,48,337.6,36,319.6,42" style="stroke:#181818;stroke-width:1;"></polygon></g><!--reverse link list to arraylist--><g class="link" data-entity-1="list" data-entity-2="arraylist" data-source-line="10" data-uid="lnk9" id="link_list_arraylist"><path codeline="10" d="M364.5212,81.2271 C351.8512,101.0071 343.41,114.2 330.75,133.96" fill="none" id="list-backto-arraylist" style="stroke:#181818;stroke-width:1;stroke-dasharray:7,7;"></path><polygon fill="none" points="374.23,66.07,359.4688,77.9908,369.5735,84.4634,374.23,66.07" style="stroke:#181818;stroke-width:1;"></polygon></g><!--reverse link list to linkedlist--><g class="link" data-entity-1="list" data-entity-2="linkedlist" data-source-line="11" data-uid="lnk10" id="link_list_linkedlist"><path codeline="11" d="M413.1804,81.2897 C425.6704,101.0697 433.97,114.2 446.45,133.96" fill="none" id="list-backto-linkedlist" style="stroke:#181818;stroke-width:1;stroke-dasharray:7,7;"></path><polygon fill="none" points="403.57,66.07,408.1072,84.4932,418.2537,78.0862,403.57,66.07" style="stroke:#181818;stroke-width:1;"></polygon></g><!--SRC=[LOx13i8W44JlVCM6anxQBsXCZ2UJ7ls1bQ9k99309iQe_owWBTiB6TxCC91d6ozeBEXZLdXsTZZjD602-j_XfQh58MRhXxFURDL7KQiVWdFMC0K_Fs0M8dCZ9PuJBcjb7AO4UXyZFgM91SZ4IFvkftM_a9fPVZkykqZN6tTolqdXrruvCkkdyF2zs5ppDlG5]--></g></svg>

Som vi ser er også `Iterable` spesialisert til element-typen. Så dersom en har en `List<String>` så har en implisitt en `Iterable<String>`, som har en `iterator()`-metode som returnerer en `Iterator<String>`, som har en `next()`-metode som returnerer en `String`.

### Implementere Iterable i egne klasser

Siden `Iterable` er et vanlig grensesnitt, så kan våre egne klasser implementere den og utnytte den kompakte for-each-syntaksen. Anta f.eks. at en har en `Library`-klasse, som bruker en `ArrayList` til å holde `Book`-objekter.

**Enkel Library-klasse:**

```java
public class Library {

    private Collection<Book> books = new ArrayList<Book>();

    public void addBook(Book book) {
        books.add(book);
    }
    
    public void removeBook(Book book) {
        books.remove(book);
    }
}
```

**Library-klasse som implementerer Iterable:**

Dersom denne klassen også implementerer `Iterable<Book>` så kan en bruke for-each-løkka for å gå gjennom `Book`-objektene i et `Library`-objekt:

```java
public class Library implements Iterable<Book> {

    // ... books-feltet og add- og remove-metodene her ...

    // fra Iterable<Book>
    public Iterator<Book> iterator() {
        return books.iterator();
    }
}
```

<svg xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" contentstyletype="text/css" data-diagram-type="CLASS" height="189px" preserveAspectRatio="none" style="width:208px;height:189px;background:#FFFFFF;" version="1.1" viewBox="0 0 208 189" width="208px" zoomAndPan="magnify"><defs></defs><g><!--class iterable--><g class="entity" data-entity="iterable" data-source-line="1" data-uid="ent0002" id="entity_iterable"><rect fill="#F1F1F1" height="64.2969" rx="2.5" ry="2.5" style="stroke:#181818;stroke-width:0.5;" width="190.1924" x="7" y="10"></rect><ellipse cx="53.9355" cy="26" fill="#B4A7E5" rx="11" ry="11" style="stroke:#181818;stroke-width:1;"></ellipse><path d="M49.8574,21.7656 L49.8574,19.6094 L57.248,19.6094 L57.248,21.7656 L54.7793,21.7656 L54.7793,29.8438 L57.248,29.8438 L57.248,32 L49.8574,32 L49.8574,29.8438 L52.3262,29.8438 L52.3262,21.7656 L49.8574,21.7656 Z " fill="#000000"></path><text fill="#000000" font-family="sans-serif" font-size="14" font-style="italic" lengthAdjust="spacing" textLength="53.9561" x="74.4355" y="30.8467">Iterable</text><rect fill="#FFFFFF" height="15.9688" style="stroke:#181818;stroke-width:1;stroke-dasharray:2,2;" width="31.8652" x="168.3271" y="7"></rect><text fill="#000000" font-family="sans-serif" font-size="12" font-style="italic" lengthAdjust="spacing" textLength="29.8652" x="169.3271" y="19.1387">Book</text><line style="stroke:#181818;stroke-width:0.5;" x1="8" x2="196.1924" y1="42" y2="42"></line><line style="stroke:#181818;stroke-width:0.5;" x1="8" x2="196.1924" y1="50" y2="50"></line><text fill="#000000" font-family="sans-serif" font-size="14" lengthAdjust="spacing" textLength="178.1924" x="13" y="66.9951">Iterator&lt;Book&gt; iterator()</text></g><!--class Library--><g class="entity" data-entity="Library" data-source-line="4" data-uid="ent0003" id="entity_Library"><rect fill="#F1F1F1" height="48" rx="2.5" ry="2.5" style="stroke:#181818;stroke-width:0.5;" width="80.9521" x="61.5" y="134"></rect><ellipse cx="76.5" cy="150" fill="#ADD1B2" rx="11" ry="11" style="stroke:#181818;stroke-width:1;"></ellipse><path d="M79.4688,155.6406 Q78.8906,155.9375 78.25,156.0781 Q77.6094,156.2344 76.9063,156.2344 Q74.4063,156.2344 73.0781,154.5938 Q71.7656,152.9375 71.7656,149.8125 Q71.7656,146.6875 73.0781,145.0313 Q74.4063,143.375 76.9063,143.375 Q77.6094,143.375 78.25,143.5313 Q78.9063,143.6875 79.4688,143.9844 L79.4688,146.7031 Q78.8438,146.125 78.25,145.8594 Q77.6563,145.5781 77.0313,145.5781 Q75.6875,145.5781 75,146.6563 Q74.3125,147.7188 74.3125,149.8125 Q74.3125,151.9063 75,152.9844 Q75.6875,154.0469 77.0313,154.0469 Q77.6563,154.0469 78.25,153.7813 Q78.8438,153.5 79.4688,152.9219 L79.4688,155.6406 Z " fill="#000000"></path><text fill="#000000" font-family="sans-serif" font-size="14" lengthAdjust="spacing" textLength="48.9521" x="90.5" y="154.8467">Library</text><line style="stroke:#181818;stroke-width:0.5;" x1="62.5" x2="141.4521" y1="166" y2="166"></line><line style="stroke:#181818;stroke-width:0.5;" x1="62.5" x2="141.4521" y1="174" y2="174"></line></g><!--reverse link iterable to Library--><g class="link" data-entity-1="iterable" data-entity-2="Library" data-source-line="5" data-uid="lnk4" id="link_iterable_Library"><path codeline="5" d="M102,92.15 C102,111.01 102,116.65 102,133.84" fill="none" id="iterable-backto-Library" style="stroke:#181818;stroke-width:1;stroke-dasharray:7,7;"></path><polygon fill="none" points="102,74.15,96,92.15,108,92.15,102,74.15" style="stroke:#181818;stroke-width:1;"></polygon></g><!--SRC=[oymhIIrAIqnELL3o1B8Iat9IRPpoyxFjb1GIYnKoeK8ArLnWsPBy8eWiH0R8rT3agkLApaaiBbRmoKmgIYogv89higdHquE90W00]--></g></svg>

**Bruk av Library med for-each-løkke:**

```java
// lag en Library-instans
Library library = new Library();

// legg til noen bøker
library.addBook(new Book(...));
library.addBook(new Book(...));

// gå gjennom bøkene med for-each-løkke
for (Book book : library) {
    // gjør noe med book her
    ...
}
```

Ved å implementere `Iterable<Book>` kan `Library`-klassen brukes direkte i for-each-løkker, noe som gjør koden mer lesbar og enklere å bruke.
