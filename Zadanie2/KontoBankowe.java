public class KontoBankowe {
    
    private double saldo;


    public KontoBankowe(double saldo) {
        this.saldo = saldo;
    }

    
    public void wplac(double kwota) {
        saldo += kwota;
    }

    
    public void wyplac(double kwota) {
        if (kwota <= saldo) {
            saldo -= kwota;
        } else {
            System.out.println("Brak wystarczających środków!");
        }
    }

    
    public double getSaldo() {
        return saldo;
    }

    
    public static void main(String[] args) {
        
        KontoBankowe konto = new KontoBankowe(1000);

        
        konto.wplac(500);

        
        konto.wyplac(200);

        System.out.println("Saldo: " + konto.getSaldo());
    } 
}  



