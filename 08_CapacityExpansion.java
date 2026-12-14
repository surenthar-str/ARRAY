import java.util.Arrays;

class Event {
    String name;

    Event(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}

public class Main {
    static Event[] growQueue(Event[] current, int newCapacity) {
        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                    "New capacity cannot be smaller than current capacity");
        }
        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {
        Event[] current = {
                new Event("Login"),
                new Event("Payment"),
                new Event("Logout")
        };
        System.out.println(Arrays.toString(growQueue(current, 5)));
    }
}
