/**
 * Et funksjonelt grensesnitt som har kun én (abstrakt) metode definert.
 * Brukes til å demonstrere lambda-uttrykk.
 */
@FunctionalInterface
public interface DoubleValueComputer {
    /**
     * Utfører en beregning på to double-verdier.
     * @param x første verdi
     * @param y andre verdi
     * @return resultatet av beregningen
     */
    public double compute(double x, double y);
}
