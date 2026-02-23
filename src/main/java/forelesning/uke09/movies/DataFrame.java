package forelesning.uke09.movies;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.function.Predicate;

/**
 * En enkel DataFrame-klasse som lagrer data i kolonner.
 * Dette for å vise et alternativ til rad-basert lagring.
 */
public class DataFrame {
    
    // Mapping fra kolonnenavn til en liste med verdier for den kolonnen
    private final Map<String, List<String>> columns = new HashMap<>();
    private final List<String> headers = new ArrayList<>();
    private int rowCount = 0;

    public void addColumn(String header) {
        headers.add(header);
        columns.put(header, new ArrayList<>());
    }

    public void addRow(String[] values) {
        if (values.length != headers.size()) {
            throw new IllegalArgumentException("Antall verdier matcher ikke antall kolonner");
        }
        for (int i = 0; i < headers.size(); i++) {
            columns.get(headers.get(i)).add(values[i]);
        }
        rowCount++;
    }

    public List<String> getColumn(String header) {
        return columns.get(header);
    }

    public int size() {
        return rowCount;
    }

    /**
     * Henter ut en spesifikk rad som en GenericHashMap (for kompatibilitet).
     */
    public GenericHashMap getRow(int index) {
        String[] rowData = new String[headers.size()];
        for (int i = 0; i < headers.size(); i++) {
            rowData[i] = columns.get(headers.get(i)).get(index);
        }
        return new GenericHashMap(headers.toArray(new String[0]), rowData);
    }

    /**
     * Teller rader som oppfyller et filter på en spesifikk kolonne.
     */
    public long countWhere(String column, Predicate<String> condition) {
        return columns.get(column).stream()
                .filter(condition)
                .count();
    }

    /**
     * Regner ut gjennomsnittet av en kolonne, hopper over verdier som ikke er tall.
     */
    public OptionalDouble averageOfColumn(String column) {
        return columns.get(column).stream()
                .filter(s -> !s.equals("\\N"))
                .mapToDouble(Double::parseDouble)
                .average();
    }
}
