[Forside](../../index.md) / [Pensum](../index.md) / [Grensesnitt](index.md)

# Collection-rammeverket

**Innhold:**

* [Innledning](#innledning)
* [Implementasjoner](#implementasjoner)
* [Grensesnittene](#grensesnittene)
  * [Set](#set)
  * [List](#list)
  * [Queue](#queue)
  * [Deque](#deque)
  * [Map](#map)

## Innledning

En collection er et objekt som representerer en gruppe objekter. Dette brukes mye i programmeringssammenheng, og for å forenkle representasjonen og manipulering av slike objekter har Java-plattformen et eget rammeverk med nyttige strukturer og optimaliserte algoritmer. Foruten å sette en standard, sparer også collection-rammeverket deg for en stor mengde implementasjon som ville tatt masse tid å programmere hver gang du trengte det.

Basen til rammeverket er fjorten grensesnitt som representerer ulike typer collections som sets, lists og maps.

## Implementasjoner

På Oracle sine sider finner man denne tabellen, som oppsummerer implementasjonene av de ulike grensesnittene ganske oversiktelig:

<table summary="General-purpose-implementations" border="2">
<caption id="General-purpose-implementations"><strong>General-purpose Implementations</strong></caption>
<tbody><tr>
<th width="15%">Interfaces</th>
<th>Hash table Implementations</th>
<th>Resizable array Implementations</th>
<th>Tree Implementations</th>
<th>Linked list Implementations</th>
<th>Hash table + Linked list Implementations</th>
</tr>
<tr>
<td><code>Set</code></td>
<td><code>HashSet</code></td>
<td>&nbsp;</td>
<td><code>TreeSet</code></td>
<td>&nbsp;</td>
<td><code>LinkedHashSet</code></td>
</tr>
<tr>
<td><code>List</code></td>
<td>&nbsp;</td>
<td><code>ArrayList</code></td>
<td>&nbsp;</td>
<td><code>LinkedList</code></td>
<td>&nbsp;</td>
</tr>
<tr>
<td><code>Queue</code></td>
<td>&nbsp;</td>
<td>&nbsp;</td>
<td>&nbsp;</td>
<td>&nbsp;</td>
<td>&nbsp;</td>
</tr>
<tr>
<td><code>Deque</code></td>
<td>&nbsp;</td>
<td><code>ArrayDeque</code></td>
<td>&nbsp;</td>
<td><code>LinkedList</code></td>
<td>&nbsp;</td>
</tr>
<tr>
<td><code>Map</code></td>
<td><code>HashMap</code></td>
<td>&nbsp;</td>
<td><code>TreeMap</code></td>
<td>&nbsp;</td>
<td><code>LinkedHashMap</code></td>
</tr>
</tbody></table>

## Grensesnittene

### Set

Et `Set` er en collection som ikke kan inneholde duplikate elementer. Grensesnittet representerer den matematiske definisjonen av en mengde, og brukes for eksempel til å holde kortene som utgjør en pokerhånd eller prosessene som kjører på en datamaskin. Man kan utføre en rekke mengde-operasjoner på et set. Disse og mer om set-grensesnittet finner du [her](https://docs.oracle.com/javase/tutorial/collections/interfaces/set.html).

### List

En `List` er en ordnet (ikke det samme som sortert) collection som kan inneholde duplikate elementer. Når man bruker lister har man ofte kontroll over hvor i listen hvert element blir satt inn og kan aksessere elementene ved hjelp av indeksposisjonene deres. Mer om list-grensesnittet [her](https://docs.oracle.com/javase/tutorial/collections/interfaces/list.html).

### Queue

En `Queue` er en collection som brukes til å holde flere elementer i prioritert rekkefølge med hensyn til prosessering. For utenom basis collection-operasjoner støtter en kø ekstra innsetting, utplukking og inspeksjons-operasjoner.

Køer ordner vanligvis, men ikke nødvendigvis, elementene etter et **FIFO** (first-in, first-out) system. Andre eksempler er køer hvor elementene ordnes etter en gitt sammenlignbar verdi, eller elementenes naturlige ordning.

Uansett hvordan køen organiseres vil elementet først i køen fjernes dersom man kaller `remove()` eller `poll()`. Mer om queue [her](https://docs.oracle.com/javase/tutorial/collections/interfaces/queue.html).

### Deque

En `Deque` fungerer på samme måte som en `Queue`, men i tillegg kan vi legge til, fjerne og se nærmere på elementer i begge ender av køen (double-ended queue). Dette gjør at en deque både kan brukes med et **FIFO** og et **LIFO** (Last-in, First-out) system. Mer [her](https://docs.oracle.com/javase/tutorial/collections/interfaces/deque.html).

### Map

Et `Map` er et objekt som mapper nøkler til verdier. Et map kan ikke inneholde duplikate nøkler, og hver nøkkel kan bare mappe til en verdi. Dersom man har brukt en Hashtabell kjenner man til konseptene bak et map.

`Map` er ikke en ordnet collection, men ved hjelp av nøkkelen kan man gjøre oppslag i konstant tid.

Mer om maps [her](https://docs.oracle.com/javase/tutorial/collections/interfaces/map.html). 

