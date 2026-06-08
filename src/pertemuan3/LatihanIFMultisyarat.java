package pertemuan3;

import java.util.Scanner;

public class LatihanIFMultisyarat {
	    public static void main(String[] args) {
	        Scanner sc =new Scanner (System.in);
	        System.out.print("Masukan  nama:");
	        String nama = sc.next();
	        System.out.print("Masukan  Password:");
	        String password = sc.next();

	        if( (nama.equalsIgnoreCase("admin")) && (password.equalsIgnoreCase("Rahasia")) ){
	            System.out.print("Selamat datang");
	        } else {
	            System.out.print("Maaf anda siapa ya???");
	        }

	    }
	}

