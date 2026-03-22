public class Ksiazka {
    private String tytul;
    private String autor;
    private int liczbaStron;
    private boolean dostepna;
    private Czytelnik wypozyczajacy;

    public Ksiazka(String tytul, String autor, int liczbaStron, boolean dostepna) {
        this.tytul = tytul;
        this.autor = autor;
        this.liczbaStron = liczbaStron;
        this.dostepna = dostepna;
    }

    public void wypiszInfo() {
        System.out.println("Tytuł: " + tytul);
        System.out.println("Autor: " + autor);
        System.out.println("Liczba stron: " + liczbaStron);
        System.out.println("Dostępna: " + (dostepna ? "Tak" : "Nie"));
    }

    public void wypozycz(Czytelnik czytelnik) {
        if (dostepna) {
            dostepna = false;
            wypozyczajacy = czytelnik;
            System.out.println("Książka \"" + tytul + "\" została wypożyczona.");
        } else {
            System.out.println("Książka \"" + tytul + "\" jest już wypożyczona.");
        }
    }

    public void zwroc() {
        if (!dostepna) {
            dostepna = true;
            wypozyczajacy = null;
            System.out.println("Książka \"" + tytul + "\" została zwrócona.");
        } else {
            System.out.println("Książka \"" + tytul + "\" jest już dostępna.");
        }
    }

    public String getTytul() {
        return tytul;
    }

    public String getAutor() {
        return autor;
    }

    public int getLiczbaStron() {
        return liczbaStron;
    }

    public boolean isDostepna() {
        return dostepna;
    }

    public Czytelnik getWypozyczajacy() {
        return wypozyczajacy;
    }
}
