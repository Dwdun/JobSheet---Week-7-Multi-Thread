class Resto {
    private int chickenStock = 100;

    public synchronized void serveCustomer(String cashierName) {
        if (chickenStock > 0) {
            try {
                Thread.sleep(10);
                
            } catch (InterruptedException e) {}
            
            chickenStock--; 
            System.out.println(cashierName + " berhasil menjual 1 ayam. Sisa stok: " + chickenStock);
        } else {
            System.out.println(cashierName + " gagal: Stok Habis!");
        }
    }

    public int getRemainingStock() {
        return chickenStock;
    }
}

public class RestoSimulasi {
    public static void main(String[] args) throws InterruptedException {
        Resto ayamJuicyLuicyGallagher = new Resto();

        // Satu Runnable task dipakai bersama oleh 3 thread (kasir)
        // Masing-masing kasir akan mencoba melayani 40 pelanggan
        Runnable task = () -> {
            for (int i = 0; i < 40; i++) {
                ayamJuicyLuicyGallagher.serveCustomer(Thread.currentThread().getName());
                // Thread.currentThread().getName() dipakai buat tau kasir mana yang sedang jalan
            }
        };

        Thread kasir1 = new Thread(task, "Kasir-A");
        Thread kasir2 = new Thread(task, "Kasir-B");
        Thread kasir3 = new Thread(task, "Kasir-C");

        kasir1.start();
        kasir2.start();
        kasir3.start();

        kasir1.join(); //nunggu kasir A beres
        kasir2.join(); //nunggu kasir B beres
        kasir3.join(); //nunggu kasir C beres

        System.out.println("--- HASIL AKHIR STOK: " + ayamJuicyLuicyGallagher.getRemainingStock() + " ---");
    }
}
