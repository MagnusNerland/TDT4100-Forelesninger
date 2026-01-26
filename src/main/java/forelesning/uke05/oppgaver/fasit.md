[Forberedelse](../forberedelse.md) / [Oppgaver](oppgaver.md)

# Fasit – Mini-oppgaver ✅

## Oppgave 1: Hvilket diagram passer? (flervalg) 🧩

**Svar:**
1. **B) Objektdiagram**  
2. **A) Klassediagram**  
3. **C) Sekvensdiagram**  
4. **D) Objekttilstandsdiagram**  

**Kort forklaring:**
- **Objektdiagram** viser konkrete objekter (instanser) med verdier og koblinger.
- **Klassediagram** viser klasser (struktur), attributter og assosiasjoner.
- **Sekvensdiagram** viser rekkefølge på kall (samspill over tid).
- **Objekttilstandsdiagram** viser tilstander og lovlige overganger for ett objekt.

## Oppgave 2: Multiplisitet → felt i kode (flervalg) 🔗

**Riktig svar: C**

## Oppgave 4: Kode en enkel assosiasjon (enveis) 🧱

Under er én mulig løsning som oppfyller kravene.

`Course`

```java
public class Course {
    private final String code;
    private final String name;

    public Course(String code, String name) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("code kan ikke være tom");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name kan ikke være tom");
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

`Student`

```java
import java.util.ArrayList;
import java.util.List;

public class Student {
    private final String name;
    private final List<Course> courses;

    public Student(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name kan ikke være tom");
        }
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public void enrollIn(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("course kan ikke være null");
        }

        // Ikke legg til samme course (samme code) flere ganger
        for (Course c : courses) {
            if (c.getCode().equals(course.getCode())) {
                return;
            }
        }
        courses.add(course);
    }

    public boolean isEnrolledIn(String code) {
        if (code == null || code.isBlank()) {
            return false;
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

    public String getName() {
        return name;
    }
}
```