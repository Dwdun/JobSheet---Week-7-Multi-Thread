class Account {
    int balance = 150;
}

public class TransferFulus {
    public static void main(String[] args) throws InterruptedException {
        Account acc1 = new Account();
        Account acc2 = new Account();

        // Thread 1: Menjumlahkan/ transfer fulus dari acc1 ke acc2
        Thread t1 = new Thread(() -> {
            synchronized (acc1) { // lock acc1 agar tidak bisa di akses thread lain sampai proses dia selesai dulu
                System.out
                        .println("lock acc1");
                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                } // diberikan jeda sleep untuk transisi ke method yg akan dilakukan selanjutnya
                  // exception digunakan sebagai error handling, saat thread posisi sleep dia bisa diinterupt proses lain
                synchronized (acc2) { // setelah itu baru lock acc 2 untuk di proses
                    System.out.println("lock acc2 , transfer ke acc2\n");
                    acc2.balance += acc1.balance;
                }
            }
        });

        // Thread 2: Menjumlahkan/ transfer fulus dari acc2 ke acc1
        Thread t2 = new Thread(() -> {
            synchronized (acc1) { // lock acc1 dulu supaya dia menunggu sampai acc1 beres (ngantri dulu)
                System.out
                        .println("tunggu dan lock acc1");
                try {
                    Thread.sleep(100);

                } catch (Exception e) {
                };
                synchronized (acc2) { // Baru lock acc2
                    System.out.println("lock acc 2, transfer ke acc1\n");
                    acc1.balance += acc2.balance;
                }
            }

        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("--- HASIL AKHIR ---");
        System.out.println("Saldo Akhir acc1: " + acc1.balance);
		System.out.println("Saldo Akhir acc2: " + acc2.balance);
    }
}
