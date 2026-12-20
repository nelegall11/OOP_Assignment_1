// Khassenov Daniyar, IT2612

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LockerRoom room = readLockers(scanner);
        if (room == null) {
            return;
        }
        System.out.println(room.getStatus());

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] words = line.split(" +");
            String command = words[0];

            if (command.equals("exit")) {
                break;
            } else if (command.equals("put")) {
                if (words.length != 3) {
                    System.out.println("Error: write put <name> <bag size>");
                } else {
                    putBag(room, words[1], words[2]);
                }
            } else if (command.equals("take")) {
                if (words.length != 2) {
                    System.out.println("Error: write take <name>");
                } else {
                    System.out.println(room.take(words[1]));
                }
            } else if (command.equals("where")) {
                if (words.length != 2) {
                    System.out.println("Error: write where <name>");
                } else {
                    System.out.println(room.where(words[1]));
                }
            } else if (command.equals("status")) {
                System.out.println(room.getStatus());
            } else if (command.equals("report")) {
                System.out.println(room.getReport());
            } else if (command.equals("day")) {
                if (words.length != 2) {
                    System.out.println("Error: write day <barcode>");
                } else {
                    runDay(room, words[1]);
                }
            } else {
                System.out.println("Error: unknown command " + command);
            }
        }
    }

    public static LockerRoom readLockers(Scanner scanner) {
        while (scanner.hasNextLine()) {
            String first = scanner.nextLine().trim();
            if (!isNumber(first)) {
                System.out.println("Error: the number of lockers must be a number");
                continue;
            }
            int n = Integer.parseInt(first);

            if (!scanner.hasNextLine()) {
                return null;
            }
            String[] sizes = scanner.nextLine().trim().split(" +");
            if (sizes.length != n) {
                System.out.println("Error: you must write " + n + " sizes");
                continue;
            }

            try {
                LockerRoom room = new LockerRoom(n);
                for (int i = 0; i < n; i++) {
                    if (!isNumber(sizes[i])) {
                        throw new IllegalArgumentException("a locker size must be 1-100");
                    }
                    room.addLocker(Integer.parseInt(sizes[i]));
                }
                return room;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        return null;
    }

    public static void putBag(LockerRoom room, String name, String sizeText) {
        if (!isNumber(sizeText)) {
            System.out.println("Error: the bag size must be a number");
            return;
        }
        try {
            Student student = new Student(name, Integer.parseInt(sizeText));
            System.out.println(room.put(student));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void runDay(LockerRoom room, String barcode) {
        if (barcode.length() != 6 || !isNumber(barcode)) {
            System.out.println("Error: a barcode must have 6 digits");
            return;
        }
        for (int i = 0; i < 6; i++) {
            int digit = barcode.charAt(i) - '0';
            putBag(room, "S" + (i + 1), "" + (digit + 1) * 5);
        }
        System.out.println(room.take("S2"));
        System.out.println(room.take("S5"));
        putBag(room, "S7", "40");
        putBag(room, "S8", "15");
        System.out.println(room.getReport());
    }

    public static boolean isNumber(String text) {
        if (text.isEmpty() || text.length() > 9) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
