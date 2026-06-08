package pertemuan3;

import java.util.Scanner;
	
public class LatihanSwitch {
	  		public static void main(String[] args) {
	        Scanner sc =new Scanner (System.in);
	        System.out.print("Masukan  Grade :");
	        String grade = sc.next();

	        switch (grade){
	            case "A" : System.out.println("Angka Mutu 4"); break;
	            case "B" : System.out.println("Angka Mutu 3"); break;
	            case "C" : System.out.println("Angka Mutu 2"); break;
	            case "D" : System.out.println("Angka Mutu 1"); break;
	            case "E" : System.out.println("Angka Mutu 0"); break;
	            default  : System.out.println("Grade tidak dikenali"); break;
	        }

	    }
	}