public class Main {
    public static void main(String[] args) {
        // Tworzymy obiekty klas Film i Piosenka
        Odtwarzalny film = new Film();
        Odtwarzalny piosenka = new Piosenka();

        // Wywołujemy metody play() i stop() na obiektach
        System.out.println("Odtwarzanie filmu:");
        film.play();
        film.stop();

        System.out.println("\nOdtwarzanie piosenki:");
        piosenka.play();
        piosenka.stop();
    }
}
