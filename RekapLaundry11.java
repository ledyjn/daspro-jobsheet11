import java.util.Scanner;

public class RekapLaundry11 {

    static void inputData(int[][] data, String[] layanan, Scanner input) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nInput berat cucian untuk layanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga, int jumlahHari) {
        System.out.println("\n=======================================================================================");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-8s", "Hari ke-" + (j + 1));
        }
        System.out.println("\n=======================================================================================");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%,-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("=======================================================================================");
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxTertinggi = 0;
        int maxTotal = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maxTotal) {
                maxTotal = totalSekarang;
                idxTertinggi = i;
            }
        }
        System.out.println("\nLayanan dengan total berat cucian tertinggi: "
                + layanan[idxTertinggi] + " (" + maxTotal + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariTersibuk = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariTersibuk = j;
            }
        }
        return idxHariTersibuk;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga, int jumlahHari) {
        long totalPendapatanSemua = 0;
        System.out.println("\n--- Rincian Pendapatan per Layanan (" + jumlahHari + " Hari) ---");
        for (int i = 0; i < data.length; i++) {
            int totalKg = totalPerLayanan(data, i);
            long pendapatan = (long) totalKg * harga[i];
            totalPendapatanSemua += pendapatan;
            System.out.printf("%-15s: %3d kg x Rp%,d = Rp%,d%n",
                    layanan[i], totalKg, harga[i], pendapatan);
        }
        System.out.printf("Total Pendapatan Keseluruhan: Rp%,d%n", totalPendapatanSemua);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = input.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = input.nextInt();
        input.nextLine(); // Membersihkan newline setelah nextInt()

        String[] layanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("\nNama layanan ke-" + (i + 1) + ": ");
            layanan[i] = input.nextLine();
            System.out.print("Harga per kg (" + layanan[i] + "): ");
            hargaPerKg[i] = input.nextInt();
            input.nextLine(); // Membersihkan newline
        }

        int[][] beratCucian = new int[layanan.length][jumlahHari];

        inputData(beratCucian, layanan, input);
        tampilTabel(beratCucian, layanan, hargaPerKg, jumlahHari);
        tampilLayananTertinggi(beratCucian, layanan);

        int idxSibuk = hariTersibuk(beratCucian);
        System.out.println("Hari tersibuk: " + (idxSibuk + 1));
        tampilPendapatan(beratCucian, layanan, hargaPerKg, jumlahHari);

        input.close();
    }
}