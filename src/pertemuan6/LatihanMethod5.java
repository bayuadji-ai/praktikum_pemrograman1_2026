package pertemuan6;

import java.util.Scanner;

class LatihanMethod5 {

    static Scanner sc = new Scanner (System.in);
    static double PHI = 3.14;
    // variable global yang dapat diakses oleh method ataupun main program

    public static double luasLingkaran () {
        System.out.print("masukan jari2 :");
        double jari2 = sc.nextDouble();
        double luas = PHI * (jari2*jari2);
        return luas; //untuk mengembalikan nilai ke pemanggil
    }

    public static void main(String[] args) {
        //ini main program
        double hasil = luasLingkaran();
        //pastikan kita menyediakan variable untuk menampung nilai dari fungsi
        System.out.println("Luas lingkaran = "+ hasil);
    }
}