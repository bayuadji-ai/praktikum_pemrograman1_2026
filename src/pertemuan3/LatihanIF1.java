package pertemuan3;

import java.util.Scanner;

public class LatihanIF1 {

	public static void main(String[] args) {
		Scanner sc =new Scanner (System.in);
		System.out.print("Masukkan Nilai : ");
		int nilai = sc.nextInt();
		
		if (nilai>=55) {
			System.out.print("Selamat Anda Lulus Praktikum");
		}
		else {
			System.out.print("Maaf Anda Belum Lulus Praktikum");
		}
		
	}
}
