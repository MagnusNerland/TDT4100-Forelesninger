[Forberedelse](../forberedelse.md) / [Fasit](fasit.md)

# Oppgaver (Uke 7) 💻
**Tema:** `interface`, `Comparable` og `Comparator`

## Oppgave 1: `Comparable` vs `Comparator` (flervalg) 🧩
Velg det alternativet som passer best.

1. Du har en klasse `Student`, og du vil at `Collections.sort(students)` skal fungere **uten** at du sender inn noen comparator. Hva må være sant?  
   A) `Student` må implementere `Comparator<Student>`  
   B) `Student` må implementere `Comparable<Student>`  
   C) `Student` må override `equals(...)`  
   D) `Student` må ligge i en `ArrayList`, ikke en `LinkedList`

2. Du vil sortere `Student`-objekter på **en annen måte enn “standard”** (f.eks. etter `age` i stedet for `name`), men du vil *ikke* endre `Student`-klassen. Hva er mest riktig?  
   A) Lag en `Comparator<Student>` og bruk `students.sort(comparator)`  
   B) Endre `compareTo(...)` i `Student` midlertidig  
   C) Bytt `List<Student>` til `Set<Student>`  
   D) Bruk `hashCode()` til å bestemme rekkefølgen

---

## Oppgave 2: Hva betyr `> 0`? (flervalg) 🔎
Du har implementert:

```java
public int compareTo(Student other) {
    return this.name.compareTo(other.name);
}
```
Hva betyr det at this.compareTo(other) > 0?

A) this og other er helt like

B) this skal komme etter other i sortert rekkefølge

C) this skal komme før other i sortert rekkefølge

D) compareTo returnerer bare -1, 0 eller 1, så dette kan ikke skje

### Oppgave 3: Sortering av filmer (middels kodeoppgave) 🎬🧱

Du skal lage en klasse `Film` og kunne sortere filmer på to måter:
1.  **Naturlig orden:** sortér på `title` (alfabetisk) ved hjelp av `Comparable`.

#### Krav ✅

**Lag klassen:**
* `Film`

**Felt:**
* `title` (String)
* `year` (int)

**Konstruktør:**
* Tar inn `title` og `year`.
* Skal kaste `IllegalArgumentException` hvis `title` er `null` eller blank.

**Implementer:**
* `Comparable<Film>` med metoden `compareTo(Film other)` som sorterer alfabetisk på tittel.
