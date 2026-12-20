// Khassenov Daniyar, IT2612

public class LockerRoomTest {
    private static int number = 0;
    private static int passed = 0;

    public static void main(String[] args) {
        LockerRoom room = newRoom();
        check("put Aliya 15", "Aliya -> locker 2 (20 l)", putText(room, "Aliya", 15));

        room = newRoom();
        check("put Aliya 20 (bag = locker)", "Aliya -> locker 2 (20 l)", putText(room, "Aliya", 20));

        room = newRoom();
        check("put Bob 1", "Bob -> locker 1 (10 l)", putText(room, "Bob", 1));

        room = newRoom();
        check("put Bob 80", "Bob -> locker 6 (80 l)", putText(room, "Bob", 80));

        room = newRoom();
        check("put Bob 81", "Error: no free locker for Bob", putText(room, "Bob", 81));

        room = newRoom();
        putText(room, "Aliya", 15);
        check("put Aliya 15, put Dias 18", "Dias -> locker 3 (20 l)", putText(room, "Dias", 18));

        room = newRoom();
        check("put Erlan 120", "Error: a bag must have 1-100 l", putText(room, "Erlan", 120));

        room = newRoom();
        check("put Erlan 0", "Error: a bag must have 1-100 l", putText(room, "Erlan", 0));

        room = newRoom();
        check("put Erlan abc", "false", "" + Main.isNumber("abc"));

        room = newRoom();
        putText(room, "Aliya", 15);
        check("put Aliya 15, put Aliya 5", "Error: Aliya already has a locker", putText(room, "Aliya", 5));

        room = newRoom();
        check("take Bob", "Error: Bob has no locker", room.take("Bob"));

        room = newRoom();
        putText(room, "Aliya", 15);
        room.take("Aliya");
        check("put Aliya 15, take Aliya, put Dias 15", "Dias -> locker 2 (20 l)", putText(room, "Dias", 15));

        room = newRoom();
        putText(room, "Dias", 25);
        check("put Dias 25, where Dias", "Dias: locker 4", room.where("Dias"));

        check("locker of size 0", "Error: a locker size must be 1-100", lockerText(0));
        check("locker of size 101", "Error: a locker size must be 1-100", lockerText(101));

        room = newRoom();
        String text;
        try {
            room.addLocker(40);
            text = "added";
        } catch (IllegalArgumentException e) {
            text = "Error: " + e.getMessage();
        }
        check("7th locker in a room for 6", "Error: the locker room is full", text);

        room = newRoom();
        putText(room, "A", 10);
        putText(room, "B", 20);
        putText(room, "C", 20);
        putText(room, "D", 30);
        putText(room, "E", 50);
        putText(room, "F", 80);
        check("all lockers busy, put G 1", "Error: no free locker for G", putText(room, "G", 1));

        System.out.println();
        System.out.println("Passed " + passed + " of " + number);
    }

    private static LockerRoom newRoom() {
        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int i = 0; i < sizes.length; i++) {
            room.addLocker(sizes[i]);
        }
        return room;
    }

    private static String putText(LockerRoom room, String name, int size) {
        try {
            return room.put(new Student(name, size));
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    private static String lockerText(int size) {
        try {
            new Locker(1, size);
            return "created";
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    private static void check(String input, String expected, String actual) {
        number++;
        String result = "FAIL";
        if (expected.equals(actual)) {
            result = "PASS";
            passed++;
        }
        System.out.println(number + " | " + input + " | " + expected + " | " + actual + " | " + result);
    }
}
