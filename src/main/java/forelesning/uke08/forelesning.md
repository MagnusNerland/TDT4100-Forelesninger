# Hva jeg skal gå igjennom i forelesningen
- Interface
- Funksjonelle interface
    - Comparator/comparable
    - Predicate
    - <flere andre slike>
    - Iterator/Iterable - vanskelige å slå hull på, men dere kommer til å forstå hvorfor de er der. Hvis jeg gjør jobben min, altså.
- FI laget som egne klasser
- FI laget som anonyme, indre klasser
- FI som parameter i metoder
- lambda-uttrykk

## Interface 
Et interface er en kontrakt, som kan sees fra to sider når man sier noe slikt som `Predicate<String> foo = new NameFilter();`
- For `NameFilter` det er en kontrakt på hva den må utføre 
- For `foo` er det en kontrakt på hva objektet kan gjøre, selv om `NameFilter` kan gjøre mer. Denne er viktig! La oss se superraskt på [Sammenlikne.java](./i_fjor/collections/Sammenlikne.java)

Interface har gradvis tatt over for bruken av arv på grunn av enkelheten som ligger i modularitetstankegangen
- En klasse kan bare arve én annen klasse
- En kan klasse kan implementere mange ulike interface.

Interface kan lages etter følgende regler:
* Et interface kan **kun** ha statiske felter (disse vil automatisk bli implementert som `public static final`)
* Alle metodene i et interface som du skal kreve at blir implementert defineres som **abstrakte** (ikke noe innhold)
* Du kan ha ekstra ikke-statiske metoder som kalles *default-metoder*, men disse har kun tilgang på verdier som vil kunne hentes fra de abstrakte metodene eller andre default-metoder. Som eksempel, hvis et interface har den abstrakte metoden `String getName();` kan man også ha default-metoden `default getNameLength(){return getName().length()}`. Default-metoder vil være synlige, og klare til bruk, av andre klasser gjennom klassen som implementerer dem.
* Alle metoder definert i et interface er automatisk `public`. 
* Du kan derimot også definere egne `private`-metoder. Disse vil da ble tilgjengelig kun for interfacet selv, da helst som hjelpemetoder for default-metodene.
* Vi har **ingen konstruktør** i interface.


## Funksjonelle interface
Mål: La språket gjøre den kjedelige jobben. 

FI kom i Java 8 (mener jeg), og har én enkel regel:
- Den kan bare ha én abstrakt metode. Av en viktig grunn
- Så kan den ha alt av statiske felt, default-metoder og slikt. (Men dette har vi ikke pleid å bry oss om)

Det viktigste med FI er at språket har blitt laget med *hull* der man kan plugge inn de ferdig definerte FI-ene. Collection-rammeverket har eksempelvis
- ...en ferdig sorteringsalgoritme `sort(...)` som bare trenger å få plugget inn en `Comparator`
- ...en ferdig sorteringsalgoritme `Collections.sort()` som automatisk sorterer objekter i en liste hvis objektene i listen implementerer `Comparable` (overfor hverandre) eller du kan sende inn en `Comparator`
- ...en metode `forEach(...)` som kaller en `Consumable` på alle elementene
- ...en metode `removeIf(...)` som sletter alle objekter som tilfredsstiller et `Predicate`
- ...en mekanisme slik at objekter som implementerer `Iterable` kan brukes i løkker som `for (String s : listOfStrings)`

### Hvordan ser et FI ut?
Det er tre måter man kan lage slike (som jeg vet om i alle fall!)
- En egen klasse
- En anonym, indre klasse
- Et lambda-uttrykk

### Hva kan man gjøre med predikat som argument i en egendefinert metode
Masse. Men i eksempelet etter I/I skal jeg vise en typisk måte, å fungere som et filter for elementer i en samling.

## Iterator og Iterable
- Hvis en klasse implementererer `Iterable` så er den i stand til å kjøres automatisk i en løkke på *den smarte* måten. 
- En klasse som gjør dette *må* implementere metoden `iterator()` - som returnerer en `Iterator`. 
- Interfacet `Iterator` har (blant annet) metodene `next()` og `hasNext()` - disse kan vi bruke til å bevege oss utover i f.eks listen, men oftest bruker vi jo den enklere måten beskrevet over.
- Vi *kan* lage oss fancy Iteratorer som [denne](./i_fjor/iterator/merging/MergingIterator.java) som implementerer veksler mellom iteratorene til to lister.

La oss bruke *debuggeren* litt på klassen [Liste.java](i_fjor/iterator/liste/Liste.java) til å vise hvordan en ArrayList implementerer Iterable. Da kan vi også se masse intreface med default-metoder!

## Funksjonelle interface
Alt jeg har sagt over har handlet om FI. Så da tenker jeg at det beste er å bare kode. 