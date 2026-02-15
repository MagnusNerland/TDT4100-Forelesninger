/**
 * Demonstrerer bruk av DoubleValueComputer-grensesnittet
 * med både anonyme klasser og lambda-uttrykk.
 */
public class DoubleValueComputerDemo {

    /**
     * Utfører en beregning med den gitte computeren.
     */
    public static void performComputation(double x, double y, DoubleValueComputer computer) {
        double result = computer.compute(x, y);
        System.out.println("compute(" + x + ", " + y + ") = " + result);
    }

    public static void main(String[] args) {
        // Direkte implementasjon (anonym klasse):
        DoubleValueComputer adder = new DoubleValueComputer() {
            @Override
            public double compute(double x, double y) {
                return x + y;
            }
        };

        // Vi kan kalle den med hva vi vil, så lenge oppførselen er
        // innenfor det Interfacet er spesifisert til å gjøre:
        DoubleValueComputer multiplier = new DoubleValueComputer() {
            @Override
            public double compute(double x, double y) {
                return x * y;
            }
        };

        System.out.println("=== Anonyme klasser ===");
        System.out.println("5 + 3 = " + adder.compute(5, 3));
        System.out.println("5 * 3 = " + multiplier.compute(5, 3));

        // Men det er jo fryktelig mye staffasje, det der. Derfor bruker
        // vi et lurt triks: Siden interfacet bare har én metode, da vet
        // vi masse. Vi vet hvor mange parametre som skal inn, hvilke typer
        // de er, og hva som skal returneres. Alt vi eeeegentlig trenger
        // å gjøre er å lempe inn de ulike parametrene, og hva som skal gjøres
        // med dem. I dette eksempelet er det to tall inn, og ett tall ut:

        // Samme som over, men med lambdafunksjoner:
        DoubleValueComputer adderLambda = (x, y) -> x + y;
        DoubleValueComputer multiplierLambda = (x, y) -> x * y;

        System.out.println("\n=== Lambda-uttrykk ===");
        System.out.println("5 + 3 = " + adderLambda.compute(5, 3));
        System.out.println("5 * 3 = " + multiplierLambda.compute(5, 3));

        // Flere eksempler på lambda-uttrykk:
        DoubleValueComputer subtractor = (x, y) -> x - y;
        DoubleValueComputer divider = (x, y) -> x / y;
        DoubleValueComputer max = (x, y) -> Math.max(x, y);
        DoubleValueComputer min = (x, y) -> Math.min(x, y);

        System.out.println("\n=== Flere lambda-eksempler ===");
        System.out.println("10 - 4 = " + subtractor.compute(10, 4));
        System.out.println("10 / 4 = " + divider.compute(10, 4));
        System.out.println("max(7, 2) = " + max.compute(7, 2));
        System.out.println("min(7, 2) = " + min.compute(7, 2));

        // Over ser vi at vi definerer lambdaer som egne variable.
        // Dette er heller ikke egentlig nødvendig, innimellom
        // trenger vi bare å gjøre dette én plass. Da er det like
        // bra å bare definere lambdaen inni selve kallet:

        // Demonstrere at lambda kan brukes som argument:
        System.out.println("\n=== Lambda som argument ===");
        performComputation(10, 5, (x, y) -> x + y);
        performComputation(10, 5, (x, y) -> x * y);
        performComputation(10, 5, (x, y) -> Math.pow(x, y));
    }
}
