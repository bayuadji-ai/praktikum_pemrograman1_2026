package pertemuan3;

import java.util.Scanner;

public class LatihanIFMultisyarat2 {
	    public static void main(String[] args) {
	        Scanner sc =new Scanner (System.in);
	        System.out.print("Masukan  Jenis Kelamin anda (L / P)?");
	        String jKelamin = sc.next();


	        if( (jKelamin.equalsIgnoreCase("L")) || (jKelamin.equalsIgnoreCase("P")) ){
	            System.out.print("Selamat anda dalam keadaan baik");
	        } else {
	            System.out.print("apakah anda orang Thailand ???");
	        }

	    }
	}
	