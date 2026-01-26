[Forberedelse](../forberedelse.md) / [Fasit](fasit.md)

### Oppgave 1: Hvilket diagram passer? (flervalg) 🧩
Velg diagramtypen som passer best for hver problemstilling:

1. Du vil vise **konkrete objekter som finnes akkurat nå**, med verdier og koblinger (f.eks. `#1: Student` koblet til `TDT4100`).  
   A) Klassediagram  B) Objektdiagram  C) Sekvensdiagram  D) Objekttilstandsdiagram

2. Du vil vise **hvilke klasser som finnes**, hvilke attributter de har, og assosiasjoner med multiplisitet.  
   A) Klassediagram  B) Objektdiagram  C) Sekvensdiagram  D) Objekttilstandsdiagram

3. Du vil vise **rekkefølgen på metodekall** når en student melder seg på et emne.  
   A) Klassediagram  B) Objektdiagram  C) Sekvensdiagram  D) Objekttilstandsdiagram

4. Du vil vise **tilstandene ett objekt kan være i** (f.eks. `Available`/`Loaned`) og hvilke metoder som gir overganger.  
   A) Klassediagram  B) Objektdiagram  C) Sekvensdiagram  D) Objekttilstandsdiagram

### Oppgave 2: Multiplisitet → felt i kode (flervalg) 🔗
Du modellerer: En `Student` kan være meldt opp i **0..** (flere) `Course`.

Hvilket felt i `Student` gir mest mening?

```java
//A
private Course course;

//B
public Course course

//C
private List<Course> courses;

//D
public List<Course> courses;

```

### Oppgave 3: Tegn et objektdiagram ✏️🧷
Tegn et **objektdiagram** (på papir eller i notater) som representerer denne situasjonen:

- Det finnes to emner:
  - `TDT4100` med navn `"Objektorientert programmering"`
  - `TDT4105` med navn `"ITGK"`
- Studenten `"Ada"` er meldt opp i begge emnene.
- Studenten `"Linus"` er kun meldt opp i `TDT4100`.

**Krav til diagrammet:**
- Du må ha med **minst 4 objekter** (2 `Course` + 2 `Student`).
- Ta med **id-er** (f.eks. `#1: Student`) og **relevante attributter** (navn, emnekode, emnenavn).
- Vis koblingene (links) mellom student-objektene og course-objektene.

> Tips: Husk at id-ene (`#1`, `#2`, …) bare er et diagram-hjelpemiddel – de er ikke en del av objektets faktiske data.

### Oppgave 4: Kode en enkel assosiasjon (enveis) 🧱 
**OBS!** Noe vanskeligere oppgave.

Du skal implementere et lite domene med `Student` og `Course`, med en **enveis assosiasjon**:  
`Student` “kjenner til” emnene sine, men `Course` kjenner ikke til studentene.

#### Krav 🔗
Lag to klasser:

**`Course`**
- Felt:
  - `code` (String)
  - `name` (String)
- Konstruktør:
  - tar inn `code` og `name`
  - kaster `IllegalArgumentException` hvis en av dem er `null` eller blank (`isBlank()`)

**`Student`**
- Felt:
  - `name` (String)
  - `courses` (en liste med `Course`)
- Konstruktør:
  - tar inn `name`
  - kaster `IllegalArgumentException` hvis `name` er `null` eller blank
- Metoder:
  - `void enrollIn(Course course)`
    - kaster `IllegalArgumentException` hvis `course` er `null`
    - legger til emnet hvis studenten ikke allerede har et emne med samme `code`
  - `boolean isEnrolledIn(String code)`
    - returnerer `true` hvis studenten har et emne med denne `code`, ellers `false`
  - `List<Course> getCourses()`
    - returnerer en **kopi** av lista (slik at andre ikke kan endre den interne lista direkte)