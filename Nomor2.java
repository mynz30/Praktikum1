import java.util.Scanner;

public class Nomor2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input nilai pertama (p): ");
        int p = Integer.parseInt(sc.nextLine());

        System.out.print("Input nilai kedua (q): ");
        int q = Integer.parseInt(sc.nextLine());

        System.out.print("Input nilai ketiga (r): ");
        int r = Integer.parseInt(sc.nextLine());

        System.out.print("Input nilai keempat (s): ");
        int s = Integer.parseInt(sc.nextLine());

        int max = p;
        int min = p;

        // nilai terbesar
        if (q > max) max = q;
        if (r > max) max = r;
        if (s > max) max = s;

        // nilai terkecil
        if (q < min) min = q;
        if (r < min) min = r;
        if (s < min) min = s;

        System.out.println("Nilai minimum = " + min);
        System.out.println("Nilai maksimum = " + max);
    }
}
