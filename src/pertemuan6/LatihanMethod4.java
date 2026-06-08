package pertemuan6;

import java.util.Scanner;

class LatihanMethod4 {

    static Scanner sc = new Scanner (System.in);
    // variable global yang dapat diakses oleh method ataupun main program

    public static void nilaiMhs (String a, int b, double c) {
        System.out.println("Nama mahasiswa : " + a);
        System.out.println("Nilai mahasiswa  : " + b);
        System.out.println("IPK mahasiswa    : " + c);
    }



    public static void main(String[] args) {
        //ini main program
        System.out.print("Masukan Nama " );
        String nama = sc.next();
        System.out.print("Masukan Nilai " );
        int nilai = sc.nextInt();
        System.out.print("Masukan IPK " );
        double ipk = sc.nextDouble();
        nilaiMhs(nama, nilai, ipk);
    }
}