package array;
import java.util.Scanner;

public class latsoalarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String[] noUjian = new String[5];
        String[] nama = new String[5];
        int[] tahunMasuk = new int[5];
        String[] jenisKelamin = new String[5];
        String[] jurusan = new String[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Masukkan No Ujian[" + i + "] : ");
            noUjian[i] = sc.nextLine();
            System.out.print("Masukkan Nama[" + i + "] : ");
            nama[i] = sc.nextLine();
            
            String kodeJurusan = noUjian[i].substring(1, 3); 
            switch (kodeJurusan) {
                case "01":
                    jurusan[i] = "Mesin";
                    break;
                case "02":
                    jurusan[i] = "Listrik";
                    break;
                case "03":
                    jurusan[i] = "RPL";
                    break;
                case "04":
                    jurusan[i] = "Teknik Sipil";
                    break;
                default:
                    jurusan[i] = "Tidak Diketahui";
            }

            char kodeGender = noUjian[i].charAt(3);
            if (kodeGender == 'L' || kodeGender == 'l') {
                jenisKelamin[i] = "Laki-Laki";
            } else if (kodeGender == 'P' || kodeGender == 'p') {
                jenisKelamin[i] = "Perempuan";
            } else if (kodeGender == 'B' || kodeGender == 'b') {
                jenisKelamin[i] = "Bisexual";
            }
            else {
                jenisKelamin[i] = "Tidak Diketahui";
            }

            int tahun = Integer.parseInt(noUjian[i].substring(noUjian[i].length() - 2));
            if (tahun <= 25) { 
                tahunMasuk[i] = 2000 + tahun;
            } else {
                tahunMasuk[i] = 1900 + tahun;
            }
        }

        System.out.println("\nDaftar Peserta Ujian");
        System.out.println("No\tNama\t\tTahun Masuk\tJenis Kelamin\tJurusan");
        System.out.println("==============================================================");
        for (int i = 0; i < 5; i++) {
            System.out.printf("%d\t%-15s\t%-15s\t%-15s\t%s\n", i, nama[i], tahunMasuk[i], jenisKelamin[i], jurusan[i]);
        }

        sc.close();
    }
}
