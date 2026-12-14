import java.util.Arrays;
import java.util.List;

public class Main {
    static List<String> resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
        return Arrays.asList(roster);
    }

    public static void main(String[] args) {
        String[] roster = {"Manager", "Developer", "Tester"};
        List<String> list = resetShiftRoster(roster, "OPEN");

        System.out.println("After reset: " + Arrays.toString(roster));

        list.set(1, "Developer");
        System.out.println("After modification: " + Arrays.toString(roster));

        try {
            list.add("Manager");
        } catch (UnsupportedOperationException e) {
            System.out.println("Add operation not allowed");
        }
    }
}
