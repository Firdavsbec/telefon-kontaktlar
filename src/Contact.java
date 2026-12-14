// Bitta kontakt
public class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public String toString() {
        return String.format("%-18s %s", name, phone);
    }
}
