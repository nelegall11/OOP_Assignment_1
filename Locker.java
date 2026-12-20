// Khassenov Daniyar, IT2612

public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be 1 or more");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        owner = null;
    }

    public boolean isFree() {
        return owner == null;
    }

    public boolean fits(Student student) {
        return isFree() && student.getBagSize() <= size;
    }

    public boolean put(Student student) {
        if (!fits(student)) {
            return false;
        }
        owner = student;
        return true;
    }

    public Student take() {
        Student student = owner;
        owner = null;
        return student;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public String getInfo() {
        String text = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            text += "free";
        } else {
            text += owner.getName() + ", bag " + owner.getBagSize() + " l";
        }
        return text;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }
}
