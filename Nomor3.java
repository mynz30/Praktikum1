import java.util.Scanner;
import java.util.Random;;

public class Nomor3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random(); 
        System.out.print("Masukkan sebuah kalimat : ");
        String kalimat = scanner.nextLine();

        int panjang = kalimat.length();
        int start = random.nextInt(panjang - 1);
        int end = start + 1 + random.nextInt(panjang - start - 1 + 1);

        System.out.print("Apa substring dari indeks " + start +  " hingga " + end + "? " );
        String jawaban = scanner.nextLine();


       String jawabanSubstr = kalimat.substring(start, end);
        if (jawaban.equals(jawabanSubstr)){
            System.out.println("✔ Benar! Keren, kamu jago string!");
        }else{
            System.out.println("✗ Kurang tepat. Jawaban yang benar: " + jawabanSubstr );
        }
    }   
}