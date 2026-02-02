[Forberedelse](../forberedelse.md) / [Fasit](fasit.md)
# Oppgaver (Uke 6) 💻

## Oppgave 1: Hva passer best? (flervalg) 🧩
Velg det alternativet som passer best.

1. Du trenger å lagre **flere emner en student er meldt opp i**, og du bryr deg om rekkefølgen (f.eks. i den rekkefølgen de ble lagt til).  
   A) `Student` har et `Course`-felt  
   B) `Student` har `List<Course>`  
   C) `Student` har `Map<Course, Integer>`  
   D) `Student` har `Set<Course>`

2. Du vil kunne slå opp et emne veldig raskt med **emnekode** (f.eks. `"TDT4100"`) uten å lete gjennom en liste.  
   A) `List<Course>`  
   B) `Set<Course>`  
   C) `Map<String, Course>`  
   D) `Map<Course, String>`

3. Du har en **toveis** assosiasjon mellom `Course` og `Student`. Når en student meldes opp i et emne, hva må du passe på?  
   A) Bare oppdatere `Student` sin liste, resten ordner seg  
   B) Bare oppdatere `Course` sin liste, resten ordner seg  
   C) Oppdatere begge sider, ellers kan objektgrafen bli inkonsistent  
   D) Det spiller ingen rolle, fordi Java holder referanser synkront

## Oppgave 2: Interface (flervalg) 🎛️
Se på koden:

```java
List<Course> courses = new ArrayList<>();
```

Hva er hovedpoenget med å skrive `List<Course>` på venstresiden?

A) `List` gjør at koden kjører raskere enn `ArrayList`  
B) Du kan bytte implementasjon (f.eks. til `LinkedList`) uten å endre resten av koden som bruker lista  
C) `ArrayList` kan ikke brukes uten `List`  
D) Det er nødvendig for at generics (`<Course>`) skal fungere  

---

## Oppgave 3: Kode en enkel assosiasjon (enveis) 🧱
Du skal implementere et lite domene med `Student` og `Course`, med en **enveis assosiasjon**:  
`Student` “kjenner til” emnene sine, men `Course` kjenner ikke til studentene.

### Krav 🔗
Lag to klasser:

### `Course`
- Felt:
  - `code` (String)
  - `name` (String)
- Konstruktør:
  - tar inn `code` og `name`
  - kaster `IllegalArgumentException` hvis en av dem er `null` eller blank (`isBlank()`)

### `Student`
- Felt:
  - `name` (String)
  - `courses` (en `List<Course>`)
- Konstruktør:
  - tar inn `name`
  - kaster `IllegalArgumentException` hvis `name` er `null` eller blank
- Metoder:
  - `void enrollIn(Course course)`
    - kaster `IllegalArgumentException` hvis `course` er `null`
    - legger til emnet hvis studenten ikke allerede har et emne med samme `code`
  - `boolean isEnrolledIn(String code)`
    - kaster `IllegalArgumentException` hvis `code` er `null` eller blank
    - returnerer `true` hvis studenten har et emne med denne `code`, ellers `false`
  - `List<Course> getCourses()`
    - returnerer en **kopi** av lista (slik at andre ikke kan endre intern lista direkte)

> Hint: For å sjekke om et emne med samme `code` finnes, kan du iterere gjennom lista og sammenligne `course.getCode()` med `code`.