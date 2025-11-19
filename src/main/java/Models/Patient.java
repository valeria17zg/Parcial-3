package Models;

public class Patient extends User{
    private String level;
    public Patient(String name, String document, String telephone, String level) {
        super(name, document, telephone);
        this.level = level;
    }

    public Patient() {
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    @Override
    public String toString() {
        return getName(); // Esto hará que el ComboBox muestre el nombre
    }
}
