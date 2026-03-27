public class Main {
    public static void main(String[] args) {
        Programista programista = new Programista("Jan", 5000, "Java");
        Menadzer menadzer = new Menadzer("Anna", 8000, 1000);

        System.out.println("Programista:");
        programista.wyswietlInfo();

        System.out.println("\nMenadżer:");
        menadzer.wyswietlInfo();
    }
}
