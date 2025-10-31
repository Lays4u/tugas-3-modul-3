import java.util.Scanner;

public class Main {

    private static final int HARGA_BEAT = 70000;
    private static final int HARGA_VARIO = 90000;
    private static final int HARGA_NMAX = 120000;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nama = getStringInput(input, "Masukkan nama penyewa: ");
        int lama = getIntInput(input, "Masukkan lama sewa (hari): ");
        int jenis = getIntInput(input, "Masukkan jenis motor (1=Beat, 2=Vario, 3=NMAX): ");

        int harga = tentukanHarga(jenis);
        if (harga == 0) {
            System.out.println("Jenis motor tidak valid!");
            return;
        }

        int total = hitungTotal(harga, lama);
        String namaMotor = getNamaMotor(jenis);

        tampilkanNota(nama, namaMotor, harga, lama, total);
    }

    private static String getStringInput(Scanner input, String pesan) {
        System.out.print(pesan);
        return input.nextLine();
    }

    private static int getIntInput(Scanner input, String pesan) {
        System.out.print(pesan);
        return Integer.parseInt(input.nextLine());
    }

    private static int tentukanHarga(int jenis) {
        switch (jenis) {
            case 1: return HARGA_BEAT;
            case 2: return HARGA_VARIO;
            case 3: return HARGA_NMAX;
            default: return 0;
        }
    }

    private static String getNamaMotor(int jenis) {
        switch (jenis) {
            case 1: return "Beat";
            case 2: return "Vario";
            case 3: return "NMAX";
            default: return "Tidak diketahui";
        }
    }

    private static int hitungTotal(int harga, int lama) {
        return harga * lama;
    }

    private static void tampilkanNota(String nama, String motor, int harga, int lama, int total) {
        System.out.println("\n--- NOTA PENYEWAAN ---");
        System.out.println("Nama Penyewa  : " + nama);
        System.out.println("Jenis Motor   : " + motor);
        System.out.println("Harga / Hari  : Rp" + harga);
        System.out.println("Lama Sewa     : " + lama + " hari");
        System.out.println("Total Bayar   : Rp" + total);
    }
}
