package Models;

public class Doctor extends User {
    public Doctor(String name, String document, String telephone) {
        super(name, document, telephone);
    }

    public Doctor() {
    }

    @Override
    public String toString() {
        return getName();
    }
}