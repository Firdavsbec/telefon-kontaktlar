// Telefon kontaktlari boshqaruv dasturi
// Talaba: Toshpo'latov Firdavs, DI-123 guruh
public class Main {
    public static void main(String[] args) {
        PhoneBook book = new PhoneBook();

        System.out.println("--- Kontakt qo'shish ---");
        book.add("Sardor", "+998901234567");
        book.add("Aziza", "+998935554433");
        book.add("Murod", "+998977001122");
        book.add("Bobur", "+998991112233");
        book.add("Dilnoza", "+998946667788");
        book.add("Kamola", "99890123");          // xato raqam
        book.add("Jasur", "+998901234567");      // takror raqam

        book.printAll("Barcha kontaktlar");

        book.search("az");
        book.search("Olim");

        System.out.println();
        book.delete("+998977001122");
        book.delete("+998900000000");

        book.sortByName();
        book.printAll("Alfavit bo'yicha");
    }
}
