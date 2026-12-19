package project005;

import java.util.Scanner;

/**
 *
 * @author cahyo
 */
public class MainPegawai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Berapa jumlah pegawai? = ");
        int jumlah = input.nextInt();
        input.nextLine();

        Pegawai[] daftarPegawai = new Pegawai[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\n=== Input Data Pegawai ke-" + (i + 1) + " ===");
            System.out.print("Masukkan nama: ");
            String nama = input.nextLine();

            System.out.print("Masukkan gaji: ");
            double gaji = input.nextDouble();

            System.out.println("Pilih Jabatan:");
            System.out.println("1. Manager");
            System.out.println("2. Staff");
            int pilihan;
            while (true) {
                System.out.print("Pilihan: ");
                pilihan = input.nextInt();
                if (pilihan == 1 || pilihan == 2) {
                    break;
                }
                System.out.println("Pilihan tidak valid. Masukkan 1 atau 2.");
            }

            if (pilihan == 1) {
                System.out.print("Masukkan tunjangan: ");
                double tunjangan = input.nextDouble();
                daftarPegawai[i] = new Manager(nama, gaji, tunjangan);
            } else {
                System.out.print("Masukkan jam lembur: ");
                int jamLembur = input.nextInt();
                System.out.print("Masukkan upah lembur per jam: ");
                double upahLembur = input.nextDouble();
                daftarPegawai[i] = new Staff(nama, gaji, jamLembur, upahLembur);
            }
            input.nextLine();
        }

        System.out.println("\n=== Data Seluruh Pegawai ===");
        for (Pegawai pegawai : daftarPegawai) {
            pegawai.tampilkanInfo();
            System.out.println("----------------------------------");
        }

        input.close();
    }
}
