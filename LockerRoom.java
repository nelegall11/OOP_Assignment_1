// Khassenov Daniyar, IT2612

public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("there must be at least 1 locker");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker findLocker(String name) {
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public String put(Student student) {
        String name = student.getName();
        if (findLocker(name) != null) {
            return "Error: " + name + " already has a locker";
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            if (lockers[i].fits(student)) {
                if (best == null || lockers[i].getSize() < best.getSize()) {
                    best = lockers[i];
                }
            }
        }

        if (best == null) {
            return "Error: no free locker for " + name;
        }
        best.put(student);
        return name + " -> locker " + best.getNumber() + " (" + best.getSize() + " l)";
    }

    public String take(String name) {
        Locker locker = findLocker(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        locker.take();
        return name + " took the bag from locker " + locker.getNumber();
    }

    public String where(String name) {
        Locker locker = findLocker(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        return name + ": locker " + locker.getNumber();
    }

    public String getStatus() {
        String text = "";
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                text += "\n";
            }
            text += lockers[i].getInfo();
        }
        return text;
    }

    public String getReport() {
        String text = "";
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            text += locker.getInfo();
            if (locker.isFree()) {
                freeVolume += locker.getSize();
            } else {
                text += ", empty " + locker.getEmptySpace() + " l";
                occupied++;
                occupiedVolume += locker.getSize();
                bagsVolume += locker.getOwner().getBagSize();
                emptyVolume += locker.getEmptySpace();
            }
            text += "\n";
        }

        text += "Occupied lockers: " + occupied + " of " + count + "\n";
        text += "Free volume: " + freeVolume + " l\n";
        text += "Occupied volume: " + occupiedVolume + " l (bags " + bagsVolume + " l, empty " + emptyVolume + " l)";
        return text;
    }

    public int getCount() {
        return count;
    }
}
