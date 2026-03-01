package pensum.designmonstre.kode.observer.v1_tightly_coupled;
import pensum.designmonstre.kode.observer.Color;

/**
 * Versjon 1: Sterkt koblet Idol-Beundrer.
 *
 * I denne versjonen lager Idol sin egen instans av Beundrer.
 * Dette gir sterke koblinger mellom klassene.
 */
public class Idol {
    private Color hairColor = Color.BLONDE;
    private Beundrer beundrer = new Beundrer();

    public Idol() {}

    public Color getHairColor() {
        return hairColor;
    }

    public void setHairColor(Color hairColor) {
        this.hairColor = hairColor;
        beundrer.hairColorChanged(hairColor);
    }

    public static void main(String[] args) {
        Idol idol = new Idol();

        System.out.println("Idol skifter hårfarge til rød...");
        idol.setHairColor(Color.RED);

        System.out.println("\nIdol skifter hårfarge til blå...");
        idol.setHairColor(Color.BLUE);
    }
}
