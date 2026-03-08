[Forside](../../index.md) / [Pensum](../index.md) / [Arv](index.md)

# Arv

*Arv (engelsk: inheritance) er en mekanisme der en klasse kan bygge videre på en annen klasse og gjenbruke dens attributter og metoder. Den nye klassen (subklasse) arver funksjonalitet fra en eksisterende klasse (superklasse) og kan i tillegg utvide eller endre oppførselen. Dette gjør det enklere å organisere kode, redusere duplisering og modellere hierarkier mellom relaterte objekter.*

**Innhold:**
* [Intro](#intro)
* [Instanser](#instanser)
* [Deklarasjoner og tilordninger](#deklarasjoner-og-tilordninger)
* [Innkapsling](#innkapsling)
* [Subklasse-synlighet med `protected`-modifikatore](#subklasse-synlighet-med-protected-modifikatoren)
* [Bruk og redefinering av metoder](#bruk-og-redefinering-av-metoder).

## Intro
Et eksempel er vist under, hvor klassen `Book` definerer attributtet `title`. Klassene `Dictionary` og `CartoonAlbum` arver fra `Book` og utvider den med henholdsvis attributtene `wordCount` og `stripCount`.

Det betyr at `Dictionary` både har sitt eget attributt `wordCount` og samtidig arver `title` fra `Book`. På samme måte har `CartoonAlbum` sitt eget attributt `stripCount`, i tillegg til det arvede `title`-attributtet. Dersom klassene også hadde hatt metoder, ville disse blitt arvet på samme måte som attributtene.


<table style="width:100%;">
<tr>
<td style="min-width:300px; vertical-align:top;" markdown="1">

*`Dictionary` og `CartoonAlbum` arver fra `Book`.*

![Arv eksempel klasser](figurer/arv_eksempel_klasser.svg)

</td>
<td style="vertical-align:top;" markdown="1">

*Java-kode med bruk av nøkkelordet `extends`.*
```java
class Book {
	String title;
}

class Dictionary extends Book {
	int wordCount;
}

class CartoonAlbum extends Book {
	int stripCount;
}  
```
</td>
</tr>
<tr>
<td style="min-width:300px; vertical-align:top;" markdown="1">

*En instans av hver klasse, hvor `Dictionary` og `CartoonAlbum`-instansene har tilstand som delvis er arvet fra `Book`.*

![Arv eksempel instanser](figurer/arv_eksempel_instanser.svg)

</td>
<td style="vertical-align:top;" markdown="1">

*Java-kode for å opprette og initialisere instanser*
```java
Book book1 = new Book();
book1.title = "Sofies verden"

Dictionary nynorsk = new Dictionary();
nynorsk.title = "Nynorskordboken"
nynorsk.wordCount = 32768

CartoonAlbum flatFirer = new CartoonAlbum();
flatFirer.title = "Flat firer"
flatFirer.stripCount = 128
```
</td>
</tr>
</table>

I eksemplet over vil `Dictionary` og `CartoonAlbum` begge være såkalte **subklasser** av `Book`, og omvendt så vil `Book` være **superklassen** til både `Dictionary` og `CartoonAlbum`. Sammen danner de et klassehierarki, som i dette tilfellet er på to nivåer, men som generelt ikke har noe begrensninger på størrelsen.

Arvingsmekanismen er i bunn og grunn enkel, men det kompliseres litt av to faktorer:
1. **Sammenhengen mellom instansiering, deklarasjonen av variabler og tilordninger.** <br/> Se følgende seksjoner: [Instanser](#instanser) og [Deklarasjoner og tilordninger](#deklarasjoner-og-tilordninger).
2. **Regler for oppførsel og innkapsling.** <br/> Se følgende seksjoner: [Innkapsling](#innkapsling), [Subklasse-synlighet med `protected`-modifikatoren](#subklasse-synlighet-med-protected-modifikatoren) og [Bruk og redefinering av metoder](#bruk-og-redefinering-av-metoder).


## Instanser
De tre objektene identifisert som `book1`, `nynorsk` og `flatFirer` er instanser av hver sin klasse, henholdsvis `Book`, `Dictionary` og `CartoonAlbum`. Samtidig, og her starter gjerne forvirringen, så sier vi at `nynorsk` og `flatFirer` også er instanser av eller er av typen `Book`, fordi de har alle egenskapene til `Book`-instanser og derfor kan betraktes som slike. 

Hvis en f.eks. bruker *instanceof*-operatoren i Java så vil den virke som vist i tabellen under:

objekt *instanceof* klasse | `Book`    | `Dictionary` | `CartoonAlbum`
-------------------------- | --------- | ------------ | --------------
`book1`                    | ✅ `true` | ❌ `false`    | ❌ `false`
`nynorsk`                  | ✅ `true` | ✅ `true`     | ✅ `true`
`flatFirer`                | ✅ `true` | ❌ `false`    | ✅ `true`

Vi ser altså at alle objektene er instanceof `Book` og at `book1` ikke er *instanceof* de to subklassene. Hvis en altså sier at et objekt er en instans av en bestemt type *T*, så betyr det ikke nødvendigvis at en brukte `new T(...)` for å lage den, men `new <T eller en subklasse av T>(...)`. Dette er analogt med at en kan si at et objekt er en instans av grensesnittet `Iterator`, selv om en en nødvendigvis ikke har brukt `new Iterator(...)` for å opprette objektet. 

## Deklarasjoner og tilordninger
Situasjonen er nokså tilsvarende med deklarasjoner og tilordninger. Når en deklarerer en variabel (eller felt eller parameter) til å være av en type `T`, så sier en at denne variablen bare kan tilordnes instanser av `T` eller  subklasse av type `T`. I koden under vises ulike tilfeller og kommentaren angir om det er lov eller ikke og hvorfor.


```java
Book book1 = new Book(); // ✅ OK siden new Book() gir et object av typen Book
Book book2 = new Dictionary(); // ✅ OK siden new Dictionary() gir et objekt av typen Book
Book book3 = new CartoonAlbum(); // ✅ OK siden new CartoonAlbum() gir et objekt av typen Book

Dictionary dict1 = new Book(); // ❌ ikke OK siden new Book() ikke gir et object av typen Dictionary
Dictionary dict2 = new Dictionary(); // ✅ OK siden new Dictionary() gir et objekt av typen Dictionary
Dictionary dict3 = new CartoonAlbum(); // ❌ ikke OK siden new CartoonAlbum() ikke gir et objekt av typen Dictionary

book1 = book2; // ✅ OK siden book2 er deklarert som Book og dette er samme type som book1-variablen 
book1 = dict1; // ✅ OK siden dict1 er deklarert som Dictionary og dette er en subklasse av typen til book1-variablen
book1 = cartoon1; // ✅ OK siden cartoon1 er deklarert som CartoonAlbum og dette er en subklasse av typen som book1-variablen er deklarert som

dict1 = book2; // ❌ ikke OK siden book2 er deklarert som Book og dette ikke er samme eller en subtype av Dictionary 
dict1 = dict2; // ✅ OK siden dict2 er deklarert som Dictionary og dette er samme type som dict1-variablen
dict1 = cartoon1; // ❌ ikke OK siden cartoon1 er deklarert som CartoonAlbum og dette ikke er samme eller en subtype av Dictionary
```

Et viktig poeng i Java er forskjellen mellom **typen til et uttrykk** og **typen til objektet uttrykket faktisk refererer til** ved kjøretid (*Til info: Et uttrykk er en kodebit som evalueres til en verdi*). Dette illustreres av følgende kode:
```java
Book book = new Dictionary(); // ✅ OK
Dictionary dict = book; // ❌ ikke OK, se forklaring under
```
Selv om `book` faktisk refererer til et `Dictionary`-objekt, er typen til variabelen `book` fortsatt `Book`. Det er denne typen kompilatoren sjekker. For at tilordningen skal være lov, må uttrykket ha typen `Dictionary` eller en subklasse av `Dictionary`.

Grunnen er at typen til et uttrykk bestemmes ved kompileringstid, ved å se på koden alene. Den faktiske typen til objektet finner man først ved kjøretid. For å kunne garantere at kode alltid er trygg, må Java derfor basere seg på uttrykkets type, ikke den faktiske verdien.

## Innkapsling
Ved innkapsling så prøver en å sikre korrekt bruk av metoder og konsistent tilstand, bla. ved å sikre at tilstanden *initialiseres* og at argumenter *valideres*. Anta at `Book` er skrevet som vist under, for å kapsle inn tilstanden ordentlig:

```java
public class Book {

   private String title;

   public Book(String title) {
      setTitle(title);
   }

   public String getTitle() {
      return title;
   }

   public void setTitle(String title) {
      if (! <sjekk at title bare inneholder bokstaver og tall>) {
          throw new IllegalArgumentException("Book titles can only contain letters and digits");
      }
      this.title = title;
   }
}
```

```java
// ❌ Feil! 

public class Dictionary {

   private int wordCount;

   // ingen initialisering av title
   public Dictionary(int wordCount) {
      this.wordCount = wordCount;
   }

   // egen validering av title
   public void setTitle(String title) {
      if (! <sjekk at title slutter på 'ordbok'>) {
          throw new IllegalArgumentException("Dictionary titles must end with 'ordbok'");
      }
      this.title = title;
   }
}
```

```java
// ✅ Riktig!

public class Dictionary {

   private int wordCount;

   // title initialiseres med super(...)
   public Dictionary(String title, int wordCount) {
      // kall først superklassens konstruktør
      super(title);
      this.wordCount = wordCount;
   }

   // bruker superklassens setTitle-metode
   public void setTitle(String title) {
      if (! <sjekk at title slutter på 'ordbok'>) {
          throw new IllegalArgumentException("Dictionary titles must end with 'ordbok'");
      }
      super.setTitle(title);
   }
}
```

Koden til `Book` sikrer to ting: 1) at `title`-attributtet får en initiell verdi og 2) at `title`-verdien alltid er en String med kun bokstaver og tall. Ettersom `Dictionary` og `CartoonBook` også er `Book`-instanser, så er det logisk at de skal følge de samme reglene. F.eks. kan ikke subklassene utelate initialisering og heller ikke slakke på kravene som stilles til tegnene i `title`. I den første implementasjonen til `Dictionary` følger vi IKKE disse reglene, og koden vår blir derfor feil. Mer spesifikt vil en få feilmelding om at 1) konstruktøren ikke kaller en konstruktør i superklassen og 2) at `title`-attributtet ikke er synlig og derfor ikke kan settes i `setTitle`-metoden. I den andre og riktige implementasjonen til `Dictionary` brukes super-nøkkelordet på to måter: 1) til å kalle superklassens konstruktør (kan bare gjøres i konstruktøren) og 2) til å kalle superklassens `setTitle`-metode (kan gjøres i alle metoder).

Slik koden er nå kan `Dictionary`-klassen ikke omgå valideringen i superklassens `setTitle`-metode og dermed heller ikke slakke på kravene. I det forrige eksempelet var dette ønsket oppførsel, men hva hvis det ikke er det? Da finnes det to mulige løsninger: enten kan man åpne for direkte tilgang til `title`-attributtet (men kun for subklasser), eller man kan la subklassen redefinere selve valideringslogikken. Disse to tilnærmingene forklares i de neste seksjonene, [Subklasse-synlighet med protected-modifikatoren](#subklasse-synlighet-med-protected-modifikatoren) og [Bruk og redefinering av metoder](#bruk-og-redefinering-av-metoder).

## Subklasse-synlighet med `protected`-modifikatoren
Attributter og metoder markert med `private` er kun være tilgjengelige innad i sine egene klasser. Dette innebærer at subklasser ikke vil kunne bruke en superklasse sine `private` metoder og attributter. Derimot finnes det en egen synlighetsmodifikator som gir subklasser (men ikke andre klasser) tilgang til attributter og metoder definert i en superklasse, nemlig `protected`. Dette kan brukes for å gi `Dictionary`-subklassen direkte tilgang til `title`-attributtet og dermed muligheten til å omgå valideringen:

<table style="width:100%;">
<tr>
<td style="vertical-align:top;" markdown="1">

```java
public class Book {

   protected String title;

   ...

   public void setTitle(String title) {
      if (! ...) {
          throw new IllegalArgumentException(...);
      }
      this.title = title;
   }
}
```

</td>
<td style="vertical-align:top;" markdown="1">

```java
public class Dictionary {

   ...

   public void setTitle(String title) {
      if (! ...) {
          throw new IllegalArgumentException(...);
      }
      // fordi title-attributtet er deklarert med protected,
      // så har vi nå lov til å endre det direkte
      this.title = title;
   }
}
```

</td>
</tr>
</table>

## Bruk og redefinering av metoder
En annen teknikk for å la en subklasse definere alternative regler for oppførsel, er å skille ut logikk i egne metoder som kan redefineres. Anta f.eks. at en forutser behovet for å definere subklasse-spesifikke regler for gyldige `title`-verdier. Dette kan håndteres som vist under:

<table style="width:100%;">
<tr>
<td style="vertical-align:top;" markdown="1">

```java
public class Book {

   private String title;

   ...

   protected boolean isValidTitle(String title) {
      return <true hvis title bare inneholder bokstaver og tall, og false ellers>
   }

   public void setTitle(String title) {
      if (! isValidTitle(title)) {
          throw new IllegalArgumentException(...);
      }
      this.title = title;
   }
}
```

</td>
<td style="vertical-align:top;" markdown="1">

```java
public class Dictionary {

   ...

   @Override
   protected boolean isValidTitle(String title) {
      return <true hvis title slutter på 'ordbok', og false ellers>
   }
}
```

</td>
</tr>
</table>

I `Book`-koden over har en lagt valideringslogikken i en egen `isValidTitle`-metode, som er gjort synlig for subklassene med `protected`-modifikatoren. `Dictionary`-klassen redefinerer denne metoden med sin egen logikk, ved å bruke `@Override`-kodeoret. Hvis en kaller `setTitle` på et objekt instansiert som `Book`, så vil `Book`-klassen sin `isValidTitle`-metode bli kalt. Men dersom objektet er en `Dictionary`-instans, så vil (den redefinerte) metoden i `Dictionary`-klassen bli brukt i stedet. Dermed kan `Dictionary`-spesifikke valideringsregler overstyre valideringsreglene i `Book`, som jo var intensjonen. `Dictionary`-klassen får altså fortsatt ikke direkte tilgang til title-attributtet, men får lov til å endre/overstyre valideringslogikken.

Ved hjelp av `protected`-modifikatoren og redefinering av metoder kan altså en superklasse tillate at visse regler endre/overstyres av en subklasse. Dersom subklassen ønsker å bruke reglene til superklassen, så kan en (selektivt) bruke metodekall med `super`-nøkkelordet. `Dictionary`-klassen kan f.eks. kalle `super.isValidTitle(title)` hvis den ønsker å (gjen)bruke superklassens logikk.