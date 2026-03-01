package pensum.designmonstre.kode.observer.v3_multiple_observers;
import pensum.designmonstre.kode.observer.Color;

import java.util.ArrayList;
import java.util.List;

/**
 * Versjon 3: Idol med støtte for flere beundrere via interface.
 *
 * Denne versjonen bruker et interface (BeundrerListener) for å støtte
 * flere typer beundrere uten å være avhengig av konkrete klasser.
 */
public class IdolV3 {
    private Color hairColor = Color.BLONDE;
    private List<BeundrerListener> beundrere = new ArrayList<>();

    public IdolV3() {}

    public Color getHairColor() {
        return hairColor;
    }

    public void setHairColor(Color hairColor) {
        this.hairColor = hairColor;
        notifyBeundrere();
    }

    /**
     * Legger til en beundrer som skal varsles om endringer.
     */
    public void addBeundrer(BeundrerListener beundrer) {
        beundrere.add(beundrer);
    }

    /**
     * Fjerner en beundrer.
     */
    public void removeBeundrer(BeundrerListener beundrer) {
        beundrere.remove(beundrer);
    }

    /**
     * Varsler alle registrerte beundrere om at hårfargen har endret seg.
     */
    public void notifyBeundrere() {
        for (BeundrerListener beundrer : beundrere) {
            beundrer.hairColorChanged(hairColor);
        }
    }

    public static void main(String[] args) {
        IdolV3 idol = new IdolV3();

        // Opprett flere beundrere
        SuperFan superFan1 = new SuperFan("Kari");
        SuperFan superFan2 = new SuperFan("Per");
        CasualFan casualFan = new CasualFan("Ola");

        // Registrer beundrerne
        idol.addBeundrer(superFan1);
        idol.addBeundrer(superFan2);
        idol.addBeundrer(casualFan);

        System.out.println("Idol skifter hårfarge til rød...");
        idol.setHairColor(Color.RED);

        System.out.println("\nIdol skifter hårfarge til blå...");
        idol.setHairColor(Color.BLUE);

        // Fjern en beundrer
        idol.removeBeundrer(superFan2);

        System.out.println("\nIdol skifter hårfarge til grønn (Per er ikke lenger registrert)...");
        idol.setHairColor(Color.GREEN);
    }
}
