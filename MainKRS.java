import java.util.Scanner;

public class MainKRS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianKRS antrian = new AntrianKRS(10);  // Maksimal antrian 10
        int pilihan;

        System.out.println("=== SISTEM ANTRIAN KRS MAHASISWA ===");
        System.out.println("Kapasitas antrian maksimal: 10 mahasiswa");
        System.out.println("Setiap DPA maksimal menangani 30 mahasiswa");
        System.out.println("=======================================\n");

        do {
            System.out.println("\n========== MENU UTAMA ==========");
            System.out.println("1. Tambah Mahasiswa ke Antrian");
            System.out.println("2. Proses KRS (2 mahasiswa)");
            System.out.println("3. Lihat Semua Antrian");
            System.out.println("4. Lihat 2 Antrian Terdepan");
            System.out.println("5. Lihat Antrian Paling Akhir");
            System.out.println("6. Lihat Jumlah Antrian");
            System.out.println("7. Lihat Jumlah Sudah Proses KRS");
            System.out.println("8. Lihat Jumlah Belum Proses KRS");
            System.out.println("9. Kosongkan Antrian");
            System.out.println("0. Keluar");
            System.out.println("=================================");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    if (antrian.isDPAPenuh()) {
                        System.out.println("DPA sudah menangani 30 mahasiswa! Program selesai.");
                        System.out.println("Total mahasiswa yang sudah diproses: " + antrian.getJumlahDiproses());
                        return;
                    }
                    if (antrian.isFull()) {
                        System.out.println("Antrian sudah penuh! (Maksimal 10 mahasiswa)");
                        break;
                    }
                    System.out.print("NIM: ");
                    String nim = sc.nextLine();
                    System.out.print("Nama: ");
                    String nama = sc.nextLine();
                    System.out.print("Prodi: ");
                    String prodi = sc.nextLine();
                    System.out.print("Kelas: ");
                    String kelas = sc.nextLine();
                    Mahasiswa mhs = new Mahasiswa(nim, nama, prodi, kelas);
                    antrian.tambahAntrian(mhs);
                    break;

                case 2:
                    if (antrian.isDPAPenuh()) {
                        System.out.println("DPA sudah menangani 30 mahasiswa! Tidak dapat memproses lagi.");
                        System.out.println("Total mahasiswa yang sudah diproses: " + antrian.getJumlahDiproses());
                        break;
                    }
                    if (antrian.isEmpty()) {
                        System.out.println("Antrian kosong, tidak ada yang diproses.");
                        break;
                    }
                    antrian.prosesKRS();
                    if (antrian.isDPAPenuh()) {
                        System.out.println("\n=== PERHATIAN ===");
                        System.out.println("DPA telah mencapai batas 30 mahasiswa!");
                        System.out.println("Program akan berakhir.");
                    }
                    break;

                case 3:
                    antrian.tampilkanSemua();
                    break;

                case 4:
                    antrian.tampilkanDuaTerdepan();
                    break;

                case 5:
                    antrian.tampilkanPalingAkhir();
                    break;

                case 6:
                    System.out.println("Jumlah mahasiswa dalam antrian: " + antrian.getJumlahAntrian());
                    break;

                case 7:
                    System.out.println("Jumlah mahasiswa yang sudah proses KRS: " + antrian.getJumlahDiproses());
                    System.out.println("Sisa kuota DPA: " + (30 - antrian.getJumlahDiproses()) + " mahasiswa");
                    break;

                case 8:
                    System.out.println("Jumlah mahasiswa yang belum proses KRS: " + antrian.getJumlahBelumProses());
                    break;

                case 9:
                    antrian.clear();
                    break;

                case 0:
                    System.out.println("\n=== RINGKASAN ===");
                    System.out.println("Total mahasiswa diproses: " + antrian.getJumlahDiproses());
                    System.out.println("Sisa mahasiswa dalam antrian: " + antrian.getJumlahAntrian());
                    System.out.println("Terima kasih telah menggunakan sistem antrian KRS!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

            if (antrian.isDPAPenuh() && pilihan != 0 && pilihan != 7) {
                System.out.println("\n=== PROGRAM BERAKHIR ===");
                System.out.println("DPA sudah mencapai batas maksimal 30 mahasiswa.");
                break;
            }

        } while (pilihan != 0);
        
        sc.close();
    }
}