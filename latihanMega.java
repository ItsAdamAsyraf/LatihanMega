// aturcara ini latihan mengira gaji bulanan pekerja
import java.util.*;
public class latihanMega{
	public static void main (String args[]){
		
		Scanner input = new Scanner(System.in);
		
		int hariBekerja = 0;
		double gajiSehari = 180.00;
		double gajiBulanan = 0;
		String nama;
		
		System.out.print("Masukkan nama perkerja: ");
		nama = input.nextLine();
		
		System.out.print("Masukkan bilangan hari bekerja sebulan(1-31): ");
		hariBekerja = input.nextInt();
		
		while( hariBekerja > 31 || hariBekerja < 1){
			System.out.println("\nRalat!Bilangan hari tidak boleh melebihi 31 hari");
			
			System.out.println("Sila masukkan semula bilangan hari bekerja");
			hariBekerja = input.nextInt();
		}
			
			gajiBulanan = hariBekerja * gajiSehari;
			System.out.println("===========================");
			System.out.println("SLIP GAJI MEGA INDUSTRIES SDN. BHD");
			System.out.println("===========================");
			
			System.out.println("Nama Pekerja: " + nama);
			System.out.println("Bilangan hari Bekerja: " + hariBekerja + " hari");
			System.out.printf("Kadar Gaji Sehari:RM % .2f\n" + gajiSehari); // printf untuk keluarkan dua titik perpuluhuna
			System.out.printf("Gaji Bulanan:RM % .2f\n " + gajiBulanan);
	}
}