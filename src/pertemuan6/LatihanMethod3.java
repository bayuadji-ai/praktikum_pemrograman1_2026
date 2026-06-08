package pertemuan6;

import java.util.Scanner;

class LatihanMethod3 {

    static Scanner sc = new Scanner (System.in);
    // variable global yang dapat diakses oleh method ataupun main program

    public static void tulisNama () {
        System.out.print("Masukan Nama " );
        String nama = sc.next();
        // variable local method, hanya dapat dikenali didalam method
        System.out.println("Nama saya adalah " + nama);
    }

    public static void tulisNRP (String nrp) {//parameter formal

        System.out.println("dengan nrp " + nrp);
    }

    public static void main(String[] args) {
        //ini main program
        tulisNama();
        System.out.print("Masukan NRP " );
        String a = sc.next();
        tulisNRP (a); //parameter actual
    }
}