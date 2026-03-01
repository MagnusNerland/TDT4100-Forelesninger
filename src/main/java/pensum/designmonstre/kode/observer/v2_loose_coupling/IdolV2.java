package pensum.designmonstre.kode.observer.v2_loose_coupling;
import pensum.designmonstre.kode.observer.Color;

/**
 * Versjon 2: Løsere koblet Idol-Beundrer.
 *
 * I denne versjonen kan Idol få satt en Beundrer utenfra.
 * Dette gir løsere koblinger mellom klassene.
 */
public class IdolV2 {
    private Color hairColor = Color.BLONDE;
    private BeundrerV2 beundrer;

    public IdolV2() {}

    public Color getHairColor() {
        return hairColor;
    }

    public void setHairColor(Color hairColor) {
        this.hairColor = hairColor;
        notifyBeundrer();
    }

    /**
     * Legger til en beundrer som skal varsles om endringer.
     */
    public void addBeundrer(BeundrerV2 beundrer) {
        this.beundrer = beundrer;
    }

    /**
     * Fjerner beundreren.
     */
    public void removeBeundrer(BeundrerV2 beundrer) {
        if (this.beundrer == beundrer) {
            this.beundrer = null;
        }
    }

    /**
     * Varsler beundreren om at hårfargen har endret seg.
     */
    public void notifyBeundrer() {
        if (this.beundrer != null) {
            beundrer.hairColorChanged(hairColor);
        }
    }

    public static void main(String[] args) {
        IdolV2 idol = new IdolV2();
        BeundrerV2 beundrer = new BeundrerV2();

        // Legg til beundreren
        idol.addBeundrer(beundrer);

        System.out.println("Idol skifter hårfarge til rød...");
        idol.setHairColor(Color.RED);

        System.out.println("\nIdol skifter hårfarge til blå...");
        idol.setHairColor(Color.BLUE);

        // Fjern beundreren
        idol.removeBeundrer(beundrer);

        System.out.println("\nIdol skifter hårfarge til grønn (ingen beundrer registrert)...");
        idol.setHairColor(Color.GREEN);
    }
}
