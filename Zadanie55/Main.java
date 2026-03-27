public class Main {
    public static void main(String[] args) {
        // Tworzymy obiekty książek
        Ksiazka ksiazka1 = new Ksiazka("Harry Potter i Kamień Filozoficzny", "J.K. Rowling");
        Ksiazka ksiazka2 = new Ksiazka("Władca Pierścieni", "J.R.R. Tolkien");
        Ksiazka ksiazka3 = new Ksiazka("1984", "George Orwell");

        // Tworzymy obiekt biblioteki
        Biblioteka biblioteka = new Biblioteka();

        // Dodajemy książki do biblioteki
        biblioteka.dodajKsiazke(ksiazka1);
        biblioteka.dodajKsiazke(ksiazka2);
        biblioteka.dodajKsiazke(ksiazka3);

        // Wyświetlamy wszystkie książki w bibliotece
        biblioteka.wyswietlWszystkie();
    }
}
