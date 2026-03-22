# Projekt Biblioteka

Prosty system zarządzania biblioteką zrealizowany w ramach ćwiczeń PGO.

## Funkcjonalności
- Zarządzanie książkami (tytuł, autor, liczba stron, dostępność).
- Obsługa czytelników (imię, nazwisko, numer karty, liczba wypożyczeń).
- Operacje biblioteczne:
    - Dodawanie książek do zasobów.
    - Wyszukiwanie książek po tytule.
    - Wypożyczanie książek przez czytelników.
    - Zwracanie książek.
    - Wyświetlanie listy dostępnych pozycji.

## Scenariusz testowy
W klasie `Main` znajduje się przygotowany scenariusz, który:
1. Inicjalizuje bibliotekę i dane czytelnika.
2. Dodaje przykładowe książki.
3. Wyświetla aktualny stan biblioteki.
4. Przeprowadza proces wypożyczenia (w tym obsługę błędów dla nieistniejących tytułów).
5. Wyświetla stan po zmianach.
6. Realizuje zwrot książki.
7. Pokazuje końcowy stan dostępnych zasobów.

## Uruchomienie
Projekt można uruchomić kompilując pliki w folderze `src` i uruchamiając klasę `Main`.
