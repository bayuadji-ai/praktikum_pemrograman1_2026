package pertemuan5;

import java.util.Scanner;

public class InputAngka {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int angka;

        do {
            System.out.print("Masukkan angka: ");
            angka = sc.nextInt();
        } while (angka >= 0);
    }
}
