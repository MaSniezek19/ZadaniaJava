public class Samochod {
    String marka;
    String model;
    int rokProdukcji;

    public Samochod(String marka, String model, int rokProdukcji) {
        this.marka = marka;
        this.model = model;
        this.rokProdukcji = rokProdukcji;
    }

    public void wyswietlInfo() {
        System.out.println("Marka: " + marka);
        System.out.println("Model: " + model);
        System.out.println("Rok produkcji: " + rokProdukcji);
    }

    public static void main(String[] args) {
        Samochod ford = new Samochod("Ford", "Focus", 2018);
        Samochod toyota = new Samochod("Toyota", "Corolla", 2020);

        ford.wyswietlInfo();
        toyota.wyswietlInfo();
    }
}
