// Telefon kitobchasi - kontaktlar massivda saqlanadi
public class PhoneBook {
    Contact[] contacts = new Contact[10];   // ko'pi bilan 10 ta kontakt
    int count = 0;                          // hozirgi kontaktlar soni

    // Telefon raqamini tekshirish: +998 va 9 ta raqam
    boolean isValidPhone(String phone) {
        if (phone.length() != 13 || !phone.startsWith("+998")) {
            return false;
        }
        for (int i = 1; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Yangi kontakt qo'shish
    void add(String name, String phone) {
        if (!isValidPhone(phone)) {
            System.out.println("Xato raqam: " + phone + " (" + name + " qo'shilmadi)");
            return;
        }
        if (findByPhone(phone) != -1) {
            System.out.println("Bu raqam allaqachon bor: " + phone);
            return;
        }
        if (count == contacts.length) {
            System.out.println("Kontaktlar joyi to'lgan!");
            return;
        }
        contacts[count] = new Contact(name, phone);
        count++;
        System.out.println("Qo'shildi: " + name);
    }

    // Ism bo'yicha qidirish (ismning bir qismi ham bo'ladi)
    void search(String text) {
        System.out.println("\n\"" + text + "\" bo'yicha qidiruv:");
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (contacts[i].name.toLowerCase().contains(text.toLowerCase())) {
                System.out.println("  " + contacts[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  Topilmadi");
        }
    }

    // Raqam bo'yicha indeksni topish
    int findByPhone(String phone) {
        for (int i = 0; i < count; i++) {
            if (contacts[i].phone.equals(phone)) {
                return i;
            }
        }
        return -1;
    }

    // Kontaktni o'chirish (raqam bo'yicha)
    void delete(String phone) {
        int index = findByPhone(phone);
        if (index == -1) {
            System.out.println("O'chirilmadi, raqam topilmadi: " + phone);
            return;
        }
        System.out.println("O'chirildi: " + contacts[index].name);
        for (int i = index; i < count - 1; i++) {
            contacts[i] = contacts[i + 1];   // keyingilarni bitta chapga suramiz
        }
        contacts[count - 1] = null;
        count--;
    }

    // Alfavit bo'yicha saralash (pufakcha usuli)
    void sortByName() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - 1 - i; j++) {
                if (contacts[j].name.compareToIgnoreCase(contacts[j + 1].name) > 0) {
                    Contact temp = contacts[j];
                    contacts[j] = contacts[j + 1];
                    contacts[j + 1] = temp;
                }
            }
        }
    }

    void printAll(String title) {
        System.out.println("\n--- " + title + " (" + count + " ta) ---");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + contacts[i]);
        }
    }
}
