package forelesning.uke06.linkedlist;

public class TestLinkedList {
    
    public static void main(String[] args) {
// Test av SimpleLinkedList
SimpleLinkedList<String> list = new SimpleLinkedList<>();

// Test 1: Tom liste
assert list.size() == 0 : "Ny liste skal ha størrelse 0";
System.out.println("✓ Test 1: Tom liste");

// Test 2: Legg til elementer først
list.addFirst("B");
list.addFirst("A");
assert list.size() == 2 : "Liste skal ha størrelse 2";
System.out.println("✓ Test 2: addFirst - størrelse ok");

// Test 3: Legg til elementer sist
list.addLast("C");
list.addLast("D");
assert list.size() == 4 : "Liste skal ha størrelse 4";
System.out.println("✓ Test 3: addLast - størrelse ok");

// Test 4: Fjern første element
String first = list.removeFirst();
assert first.equals("A") : "Første element skal være A";
assert list.size() == 3 : "Liste skal ha størrelse 3 etter removeFirst";
System.out.println("✓ Test 4: removeFirst returnerer riktig verdi");

// Test 5: Fjern flere elementer
String second = list.removeFirst();
assert second.equals("B") : "Andre element skal være B";
String third = list.removeFirst();
assert third.equals("C") : "Tredje element skal være C";
assert list.size() == 1 : "Liste skal ha størrelse 1";
System.out.println("✓ Test 5: removeFirst - FIFO-orden bevares");

// Test 6: Fjern siste element
String last = list.removeFirst();
assert last.equals("D") : "Siste element skal være D";
assert list.size() == 0 : "Listen skal være tom";
System.out.println("✓ Test 6: Tømme listen fullstendig");

// Test 7: Blandet bruk
list.addLast("1");
list.addFirst("0");
list.addLast("2");
assert list.size() == 3 : "Liste skal ha 3 elementer";
assert list.removeFirst().equals("0") : "Første skal være 0";
assert list.removeFirst().equals("1") : "Andre skal være 1";
assert list.removeFirst().equals("2") : "Tredje skal være 2";
System.out.println("✓ Test 7: Blandet addFirst/addLast/removeFirst");

System.out.println("\n✅ Alle tester kjørte vellykket!");
        
    }
}
