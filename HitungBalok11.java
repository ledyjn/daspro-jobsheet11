import java.util.Scanner;

public class HitungBalok11 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, LP, vol;

        for (int i = 1; i <= 3; i++) {
            System.out.println("Balok ke-" + i);
            System.out.println("Masukkan panjang balok ke-" + i);
            p = input.nextInt();
            System.out.println("Masukkan lebar balok ke-" + i);
            l = input.nextInt();
            System.out.println("Masukkan tinggi balok ke-" + i);
            t = input.nextInt();

            LP = hitungLuasPermukaanBalok(p, l, t);
            System.out.println("Luas Permukaan Balok ke-" + i + " adalah " + LP);
            vol = hitungVolume(t, p, l);
            System.out.println("Volume Balok ke-" + i + " adalah " + vol);
        }

        input.close();
    }
}