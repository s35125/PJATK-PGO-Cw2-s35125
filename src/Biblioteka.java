public class Biblioteka {
    private Ksiazka[] ksiazki;
    private int liczbaKsiazek;

    public Biblioteka(int pojemnosc) {
        this.ksiazki = new Ksiazka[pojemnosc];
        this.liczbaKsiazek = 0;
    }

    public void dodajKsiazke(Ksiazka ksiazka) {
        if (liczbaKsiazek < ksiazki.length) {
            ksiazki[liczbaKsiazek] = ksiazka;
            liczbaKsiazek++;
        } else {
            System.out.println("Biblioteka jest pełna, nie można dodać więcej książek.");
        }
    }

    public void wypiszDostepneKsiazki() {
        System.out.println("Dostępne książki:");
        for (int i = 0; i < liczbaKsiazek; i++) {
            if (ksiazki[i].isDostepna()) {
                ksiazki[i].wypiszInfo();
                System.out.println("--------------------");
            }
        }
    }

    public Ksiazka znajdzKsiazkePoTytule(String tytul) {
        for (int i = 0; i < liczbaKsiazek; i++) {
            if (ksiazki[i].getTytul().equalsIgnoreCase(tytul)) {
                return ksiazki[i];
            }
        }
        return null;
    }

    public int policzDostepneKsiazki() {
        int licznik = 0;
        for (int i = 0; i < liczbaKsiazek; i++) {
            if (ksiazki[i].isDostepna()) {
                licznik++;
            }
        }
        return licznik;
    }

    public void wypozyczKsiazke(String tytul, Czytelnik czytelnik) {
        Ksiazka ksiazka = znajdzKsiazkePoTytule(tytul);
        if (ksiazka != null) {
            if (ksiazka.isDostepna()) {
                ksiazka.wypozycz(czytelnik);
                czytelnik.zwiekszLiczbeWypozyczen();
                System.out.println("Książka \"" + tytul + "\" została wypożyczona przez " + czytelnik.toString());
            } else {
                System.out.println("Książka \"" + tytul + "\" jest niedostępna.");
            }
        } else {
            System.out.println("Nie znaleziono książki o tytule: " + tytul);
        }
    }

    public Ksiazka[] getKsiazki() {
        return ksiazki;
    }

    public int getLiczbaKsiazek() {
        return liczbaKsiazek;
    }

    public void zwrocKsiazke(String tytul, Czytelnik czytelnik) {
        Ksiazka ksiazka = znajdzKsiazkePoTytule(tytul);
        if (ksiazka != null) {
            if (!ksiazka.isDostepna()) {
                if (ksiazka.getWypozyczajacy() != null && ksiazka.getWypozyczajacy().getNumerKarty() == czytelnik.getNumerKarty()) {
                    ksiazka.zwroc();
                    czytelnik.zmniejszLiczbeWypozyczen();
                    System.out.println("Książka \"" + tytul + "\" została zwrócona przez " + czytelnik.toString());
                } else {
                    System.out.println("Książka \"" + tytul + "\" nie może być zwrócona przez " + czytelnik.toString() + " - nie jest jej wypożyczającym.");
                }
            } else {
                System.out.println("Książka \"" + tytul + "\" już jest w bibliotece.");
            }
        } else {
            System.out.println("Nie znaleziono książki o tytule: " + tytul);
        }
    }
}
