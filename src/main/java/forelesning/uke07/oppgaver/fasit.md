[Forberedelse](../forberedelse.md) / [Oppgaver](oppgaver.md)

# Fasit (Uke 7) ✅
**Tema:** `interface`, `Comparable` og `Comparator`

## Oppgave 1: `Comparable` vs `Comparator` (flervalg) 🧩

1. **Riktig svar: B)** `Student` må implementere `Comparable<Student>`  
   **Hvorfor:** `Collections.sort(students)` uten comparator bruker *naturlig orden* (natural ordering). Den finnes bare hvis elementtypen implementerer `Comparable<T>`.

2. **Riktig svar: A)** Lag en `Comparator<Student>` og bruk `students.sort(comparator)`  
   **Hvorfor:** Når du vil sortere på en alternativ måte uten å endre klassen, er `Comparator` “riktig verktøy”. Du kan lage flere forskjellige comparators (f.eks. etter alder, navn, studieprogram, osv.) uten å endre `Student`.

---

## Oppgave 2: Hva betyr `> 0`? (flervalg) 🔎

**Riktig svar: B)** `this` skal komme **etter** `other` i sortert rekkefølge.

**Hvorfor:** `compareTo` returnerer:
- `< 0` hvis `this` er “mindre” enn `other` (kommer før)
- `0` hvis de regnes som like i sorteringsrekkefølge
- `> 0` hvis `this` er “større” enn `other` (kommer etter)

Her betyr det konkret: `this.name` er alfabetisk **etter** `other.name`.

> Tips (markdown): skriv dette som ``this.compareTo(other) > 0`` (inline code), eller `\> 0` hvis du vil skrive det uten kode-format.

---

## Oppgave 3: Sortering av filmer (middels kodeoppgave) 🎬🧱

Under er en mulig løsning som oppfyller kravene.  
(Dette er “kun” naturlig sortering på `title` via `Comparable`.)

```java
public class Film implements Comparable<Film> {
    private final String title;
    private final int year;

    public Film(String title, int year) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title cannot be null/blank");
        }
        this.title = title;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    @Override
    public int compareTo(Film other) {
        if (other == null) {
            throw new IllegalArgumentException("other cannot be null");
        }
        return this.title.compareTo(other.title);
    }
}
