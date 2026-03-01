package pensum.designmonstre.kode.observer.v3_multiple_observers;
import pensum.designmonstre.kode.observer.Color;

/**
 * En casual fan som følger med på Idol, men ikke er like ivrig.
 * Implementerer BeundrerListener for å motta varsler.
 */
public class CasualFan implements BeundrerListener {
    private String name;
    private Color hairColor;

    public CasualFan(String name) {
        this.name = name;
    }

    @Override
    public void hairColorChanged(Color newHairColor) {
        this.hairColor = newHairColor;
        System.out.println(name + " (CasualFan): " + "Kult, kanskje jeg prøver " + hairColor + " en dag...");
    }
}
