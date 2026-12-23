import java.util.*;

class Desk {
    static final String TITLE = "Team 09 Rail";
    final Map<String,String> routes = Map.of("101","Mandya to Mysuru","102","Mandya to Bengaluru");
    final Map<Integer,Ticket> tickets = new LinkedHashMap<>();
    record Ticket(String train, String name) {}
    int next = 1001;
    int remaining(String train) {
        return 2 - (int) tickets.values().stream().filter(t -> t.train().equals(train)).count();
    }
    boolean valid(String name) {
        return name.length() <= 50 && name.matches("[\\p{L}][\\p{L} .'-]*");
    }
}
interface Action {
    String run(Desk d, String train, String input);
}
