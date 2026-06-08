package pertemuan4;

import java.util.Scanner;

public class LatihanFor2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String nama;
        
        System.out.print("Masukan Nama Anda : ");
        nama = sc.next();
        
        for (int i = 1; i <= 5; i++) {
            System.out.println(nama);
        }
    }
}
