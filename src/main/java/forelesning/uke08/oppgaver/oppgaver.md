[Forside](../../../index.md) / [Forelesninger](../../index.md) / [Uke 8](../index.md) / [Forberedelse](../forberedelse.md) / [Fasit](fasit.md)

# Oppgaver (Uke 8) 
**Tema:** Funksjonelle grensesnitt, lambda, `Iterator` og `Iterable`

## Oppgave 1: Funksjonelle grensesnitt (flervalg) 
Velg det alternativet som passer best.

1. Du vil representere en “regel” som tar inn en `Student` og returnerer `true/false` (typisk filtrering). Hvilket interface passer best?  
   A) `Consumer<Student>`  
   B) `Predicate<Student>`  
   C) `Function<Student, Boolean>`  
   D) `Supplier<Student>`

2. Du vil representere en “regel” som tar inn en `Student` og returnerer en `String` (f.eks. `getName()`), altså en transformasjon. Hvilket interface passer best?  
   A) `Function<Student, String>`  
   B) `Consumer<Student>`  
   C) `Supplier<String>`  
   D) `UnaryOperator<String>`

3. Du vil representere en “regel” som **ikke tar inn noe**, men leverer en verdi (f.eks. et tilfeldig tall eller et nytt objekt). Hvilket interface passer best?  
   A) `Consumer<Integer>`  
   B) `Supplier<Integer>`  
   C) `Function<Void, Integer>`  
   D) `Predicate<Integer>`



## Oppgave 2: Lambda og metodereferanser (flervalg) 

1. Hva er mest korrekt å si om lambda i Java?  
   A) Lambda er en frittstående funksjon (som i Python)  
   B) Lambda blir en instans av et funksjonelt interface (et objekt)  
   C) Lambda kan brukes med alle interface  
   D) Lambda kan kun brukes med `List`

2. Hvilken metodereferanse tilsvarer best lambdaen `s -> s.toUpperCase()`?  
   A) `String::toUpperCase`  
   B) `System.out::println`  
   C) `Integer::parseInt`  
   D) `String::new`

3. Hvilken metodereferanse tilsvarer best lambdaen `() -> new ArrayList<>()`?  
   A) `ArrayList::add`  
   B) `List::new`  
   C) `ArrayList::new`  
   D) `Collections::new`

