package Models;

public class User{
    private String name;
    private String document;
    private String telephone;


    public User(String name, String document, String telephone) {
        this.name = name;
        this.document = document;
        this.telephone = telephone;
    }

    public User() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", document='" + document + '\'' +
                ", telephone='" + telephone + '\'' +
                '}';
    }
}
