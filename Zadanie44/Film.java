public class Film implements Odtwarzalny {
    @Override
    public void play() {
        System.out.println("Wyświetlam obraz...");
    }

    @Override
    public void stop() {
        System.out.println("Zatrzymuję film...");
    }
}
