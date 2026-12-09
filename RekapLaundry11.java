import java.util.Scanner;

public class RekapLaundry11 {

    static void inputData(int[][] data, String[] layanan, String[] hari, Scanner input) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nInput berat cucian untuk layanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari " + hari[j] + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\n=======================================================================================");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-8s", h);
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

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        long totalPendapatanSemua = 0;
        System.out.println("\n--- Rincian Pendapatan per Layanan (6 Hari) ---");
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

        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] hargaPerKg = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

        int[][] beratCucian = new int[layanan.length][hari.length];

        inputData(beratCucian, layanan, hari, input);
        tampilTabel(beratCucian, layanan, hargaPerKg, hari);
        tampilLayananTertinggi(beratCucian, layanan);

        int idxSibuk = hariTersibuk(beratCucian);
        System.out.println("Hari tersibuk: " + hari[idxSibuk]);

        tampilPendapatan(beratCucian, layanan, hargaPerKg);

        input.close();
    }
}