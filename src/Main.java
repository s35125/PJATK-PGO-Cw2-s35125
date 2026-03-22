//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Ksiazka ksiazka1 = new Ksiazka("Władca Pierścieni", "J.R.R. Tolkien", 1178, true);
        Ksiazka ksiazka2 = new Ksiazka("Harry Potter i Kamień Filozoficzny", "J.K. Rowling", 328, true);
        Ksiazka ksiazka3 = new Ksiazka("Wiedźmin: Ostatnie życzenie", "Andrzej Sapkowski", 332, false);


        System.out.println("--- Test klasy Ksiazka ---");

        System.out.println("Test metody wypiszInfo()");
        ksiazka1.wypiszInfo();
        System.out.println();
        ksiazka2.wypiszInfo();
        System.out.println();
        ksiazka3.wypiszInfo();
        System.out.println();

        System.out.println("Test metody wypozycz()");
        ksiazka1.wypozycz();
        System.out.println();

        System.out.println("Test metody zwroc()");
        ksiazka1.zwroc();
        System.out.println();

        System.out.println("Test wypozyczenia już wypożyczonej książki");
        ksiazka2.wypozycz();
        ksiazka2.wypozycz();
        System.out.println();

        System.out.println("Test zwrotu już dostępnej książki");
        ksiazka3.zwroc();
        System.out.println();

        System.out.println("--- Test klasy Czytelnik ---");
        Czytelnik c1 = new Czytelnik("Jan", "Kowalski", 101, 2);
        Czytelnik c2 = new Czytelnik("Anna", "Nowak", 102, 5);

        System.out.println("Dane pierwszego czytelnika:");
        c1.wypiszDane();
        System.out.println("Zwiększenie liczby wypożyczeń dla Jana...");
        c1.zwiekszLiczbeWypozyczen();
        c1.wypiszDane();
        System.out.println();

        System.out.println("Dane drugiego czytelnika:");
        c2.wypiszDane();
        System.out.println("Zmniejszenie liczby wypożyczeń dla Anny...");
        c2.zmniejszLiczbeWypozyczen();
        c2.wypiszDane();

        System.out.println("--- Test klasy Biblioteka ---");
        Biblioteka biblioteka = new Biblioteka(5);
        biblioteka.dodajKsiazke(ksiazka1);
        biblioteka.dodajKsiazke(ksiazka2);
        biblioteka.dodajKsiazke(ksiazka3);

        System.out.println("Liczba dostępnych książek: " + biblioteka.policzDostepneKsiazki());
        biblioteka.wypiszDostepneKsiazki();

        System.out.println("Szukanie książki 'Władca Pierścieni':");
        Ksiazka znaleziona = biblioteka.znajdzKsiazkePoTytule("Władca Pierścieni");
        if (znaleziona != null) {
            znaleziona.wypiszInfo();
        } else {
            System.out.println("Nie znaleziono książki.");
        }

        System.out.println("\nWypożyczanie 'Władca Pierścieni'...");
        if (znaleziona != null) znaleziona.wypozycz();

        System.out.println("Liczba dostępnych książek po wypożyczeniu: " + biblioteka.policzDostepneKsiazki());
        biblioteka.wypiszDostepneKsiazki();
    }
}