[Forberedelse](../forberedelse.md) / [Oppgaver](oppgaver.md)

# Fasit (Uke 6) ✅

## Oppgave 1: Hva passer best? (flervalg) 🧩

1. **Riktig svar: B**  
   `List<Course>` passer når du vil ha en samling med rekkefølge og mulige duplikater (selv om du ofte vil unngå duplikater med validering).

2. **Riktig svar: C**  
   `Map<String, Course>` lar deg slå opp direkte på emnekode uten å lete gjennom en liste.

3. **Riktig svar: C**  
   I toveis assosiasjon må du oppdatere begge sider for å unngå inkonsistens i objektgrafen.

## Oppgave 2: Interface (flervalg) 🎛️
**Riktig svar: B**  
Poenget er å kode mot “kontrakten” (`List`) og ikke binde seg til en bestemt implementasjon (`ArrayList`). Da kan du bytte implementasjon senere uten at resten av koden må endres.

## Oppgave 3: Kode en enkel assosiasjon (enveis) 🧱
Et eksempel på implementasjon:
### `Course.java`
```java
public class Course {
    private final String code;
    private final String name;

    public Course(String code, String name) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("code cannot be null/blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name cannot be null/blank");
        }
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}
```
### `Student.java`
```java
import java.util.ArrayList;
import java.util.List;

public class Student {
    private final String name;
    private final List<Course> courses;

    public Student(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name cannot be null/blank");
        }
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void enrollIn(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("course cannot be null");
        }
        // Ikke legg til hvis samme code finnes fra før
        if (!isEnrolledIn(course.getCode())) {
            courses.add(course);
        }
    }

    public boolean isEnrolledIn(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("code cannot be null/blank");
        }
        for (Course c : courses) {
            if (c.getCode().equals(code)) {
                return true;
            }
        }
        return false;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses); // kopi
    }
}

```
