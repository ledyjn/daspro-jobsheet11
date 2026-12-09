import java.util.Scanner;

public class BankSampah11 {

    static double[] inputSetoran(int n, Scanner input) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n--- Daftar Berat Setoran Nasabah ---");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d: %.2f kg%n", (i + 1), setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double beratKg, double hargaPerKg) {
        return beratKg * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxTerbanyak = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbanyak]) {
                idxTerbanyak = i;
            }
        }
        return idxTerbanyak;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double HARGA_PER_KG = 3000.0;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = input.nextInt();

        double[] dataSetoran = inputSetoran(n, input);
        tampilSetoran(dataSetoran);

        System.out.println("\n--- Rincian Saldo Nasabah (Rp3.000/kg) ---");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldoNasabah = hitungSaldo(dataSetoran[i], HARGA_PER_KG);
            System.out.printf("Saldo nasabah ke-%d: Rp%,.0f%n", (i + 1), saldoNasabah);
        }

        double totalBerat = totalSetoran(dataSetoran);
        double totalSaldoSemua = hitungSaldo(totalBerat, HARGA_PER_KG);

        System.out.println("\n--- Ringkasan Bank Sampah ---");
        System.out.printf("Total berat setoran seluruh nasabah: %.2f kg%n", totalBerat);
        System.out.printf("Total saldo seluruh nasabah: Rp%,.0f%n", totalSaldoSemua);

        int idxTerbanyak = nasabahTerbanyak(dataSetoran);
        System.out.printf("Nasabah dengan setoran terbanyak: Nasabah ke-%d (%.2f kg)%n",
                (idxTerbanyak + 1), dataSetoran[idxTerbanyak]);

        input.close();
    }
}