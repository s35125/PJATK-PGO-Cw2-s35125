//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SCENARIUSZ DZIAŁANIA BIBLIOTEKI ===");

        // 1. Inicjalizacja biblioteki i czytelnika
        Biblioteka biblioteka = new Biblioteka(10);
        Czytelnik czytelnik = new Czytelnik("Jan", "Kowalski", 12345, 0);

        // 2. Dodanie książek
        System.out.println("\n--- 1. Dodawanie książek do biblioteki ---");
        biblioteka.dodajKsiazke(new Ksiazka("Wiedźmin: Ostatnie życzenie", "Andrzej Sapkowski", 332, true));
        biblioteka.dodajKsiazke(new Ksiazka("Władca Pierścieni", "J.R.R. Tolkien", 1178, true));
        biblioteka.dodajKsiazke(new Ksiazka("Harry Potter i Kamień Filozoficzny", "J.K. Rowling", 328, true));
        biblioteka.dodajKsiazke(new Ksiazka("Hobbit", "J.R.R. Tolkien", 310, true));
        System.out.println("Dodano książki.");

        // 3. Wypisanie dostępnych książek
        System.out.println("\n--- 2. Wypisanie dostępnych książek ---");
        biblioteka.wypiszDostepneKsiazki();

        // 4. Wypożyczenie książek
        System.out.println("\n--- 3. Wypożyczanie książek ---");
        biblioteka.wypozyczKsiazke("Wiedźmin: Ostatnie życzenie", czytelnik);
        biblioteka.wypozyczKsiazke("Hobbit", czytelnik);

        // Próba wypożyczenia nieistniejącej książki
        biblioteka.wypozyczKsiazke("Nieistniejący Tytuł", czytelnik);

        // 5. Ponowne wypisanie dostępnych książek
        System.out.println("\n--- 4. Dostępne książki po wypożyczeniu ---");
        biblioteka.wypiszDostepneKsiazki();

        // 6. Informacje o czytelniku
        System.out.println("\n--- 5. Informacje o czytelniku ---");
        czytelnik.wypiszDane();

        // 7. Zwrot książki
        System.out.println("\n--- 6. Zwrot książki ---");
        biblioteka.zwrocKsiazke("Wiedźmin: Ostatnie życzenie", czytelnik);

        // 8. Ostateczna lista dostępnych książek
        System.out.println("\n--- 7. Ostateczna lista dostępnych książek ---");
        biblioteka.wypiszDostepneKsiazki();

        System.out.println("\n=== KONIEC SCENARIUSZA ===");
    }
}