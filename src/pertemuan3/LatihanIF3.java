package pertemuan3;

import java.util.Scanner;

public class LatihanIF3 {

	public static void main(String[] args) {
		Scanner sc =new Scanner (System.in);
		System.out.print("Masukkan Nilai : ");
		int iNilai = sc.nextInt();
		
		if (iNilai >= 80) {
			System.out.print("A");
		}else if (iNilai >= 65) {
			System.out.print("B");
		}else if (iNilai >= 50) {
			System.out.print("C");
		}else if (iNilai >= 35) {
			System.out.print("D");
		}else {
			System.out.print("E");
		}
	}
}
