import java.util.Scanner;

//class tugas penjumlahan
class PenjumlahanTugas extends Thread {
    private int angkaAwal;
    private int angkaAkhir;
    private long hasilJumlah = 0;

    //constructor
    public PenjumlahanTugas(int angkaAwal, int angkaAkhir, String nama) {
        super(nama);
        this.angkaAwal = angkaAwal;
        this.angkaAkhir = angkaAkhir;
    }

    //method thread ketika di start
    @Override
    public void run() {
        //tugas utama
        System.out.println(Thread.currentThread().getName() + ": Menjumlahkan " + angkaAwal + " - " + angkaAkhir);
        //looping penjumlahan
        for (int i = angkaAwal; i <= angkaAkhir; i++) {
            hasilJumlah += i;
        }
    }

    public long gethasilJumlah() {
        return hasilJumlah;
    }
}

//driver
public class PenjumlahanParalel {
    public static void main(String[] args) {
        int jumlahThread;
        int Akhir;
        int interval;
        int angkaAwal;
        int angkaAkhir;
        Scanner input = new Scanner(System.in);

        //input jumlah threads
        System.out.println("Masukan jumlah Thread: ");
        jumlahThread = input.nextInt();
        
        //input angka akhir
        System.out.print("Masukkan Angka Akhir: ");
        Akhir = input.nextInt();
        
        //tempat simpan threads
        PenjumlahanTugas[] threads = new PenjumlahanTugas[jumlahThread];
        interval = Akhir / jumlahThread;
        
        System.out.println("Tugas masing-masing Threads");

        for (int i = 0; i < jumlahThread; i++) {
            //menentukan angka awal
            angkaAwal = (i * interval) + 1;
            //menentukan angkaa akhir
            if (i == jumlahThread - 1) {
                // Kalau ini adalah thread yang terakhir 
                angkaAkhir = Akhir;
            } else {
                // Kalau bukan thread terakhir (thread 1, 2, atau 3)
                angkaAkhir = (i + 1) * interval;
            }
            
            //buat threads
            threads[i] = new PenjumlahanTugas(angkaAwal, angkaAkhir, "Thread " + (i + 1));
            //mulai bekerja paralel
            threads[i].start();
        }
        
        long totalAkhir = 0;
        long hasil;

        try{
            for (int i = 0; i<jumlahThread; i++){
                //menahan main program
                threads[i].join();
                //ambil hasil
                hasil = threads[i].gethasilJumlah();

                totalAkhir += hasil;
            } 
        } catch (InterruptedException e) {
            System.out.println("Terjadi kesalahan pada thread: " + e.getMessage());
        }
        
        System.out.println("Total penjumlahan 1 sampai " + Akhir + " adalah: " + totalAkhir);
        input.close();

        }
    }
