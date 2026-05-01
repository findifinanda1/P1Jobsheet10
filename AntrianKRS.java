public class AntrianKRS {
    Mahasiswa[] data;
    int front;
    int rear;
    int size;
    int max;
    int jumlahDiproses;  

    public AntrianKRS(int n) {
        max = n;
        data = new Mahasiswa[max];
        size = 0;
        front = rear = -1;
        jumlahDiproses = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == max;
    }

    public void clear() {
        if (!isEmpty()) {
            front = -1;
            rear = -1;
            size = 0;
            System.out.println("Antrian berhasil dikosongkan");
        } else {
            System.out.println("Antrian sudah kosong");
        }
    }

    public void tambahAntrian(Mahasiswa m) {
        if (isFull()) {
            System.out.println("Antrian penuh! Maksimal 10 mahasiswa.");
            return;
        }
        if (isEmpty()) {
            front = rear = 0;
        } else {
            if (rear == max - 1) {
                rear = 0;
            } else {
                rear++;
            }
        }
        data[rear] = m;
        size++;
        System.out.println(m.nama + " berhasil masuk ke antrian KRS.");
    }

    public void prosesKRS() {
        if (isEmpty()) {
            System.out.println("Antrian kosong, tidak ada mahasiswa yang diproses.");
            return;
        }

        int jumlahDiprosesSekarang = 0;
        
        for (int i = 0; i < 2; i++) {
            if (isEmpty()) {
                break;
            }
            Mahasiswa m = data[front];
            System.out.println("Memproses KRS untuk: ");
            System.out.print("  ");
            m.tampilkanData();
            
            if (size == 1) {
                front = rear = -1;
            } else {
                if (front == max - 1) {
                    front = 0;
                } else {
                    front++;
                }
            }
            size--;
            jumlahDiproses++;
            jumlahDiprosesSekarang++;
        }
        
        System.out.println("Total mahasiswa yang diproses kali ini: " + jumlahDiprosesSekarang);
    }

    public void tampilkanSemua() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("\nDaftar Mahasiswa dalam Antrian KRS:");
        System.out.println("No  NIM          NAMA            PRODI   KELAS");
        System.out.println("-----------------------------------------------");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % max;
            System.out.print((i + 1) + ".  ");
            data[index].tampilkanData();
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Jumlah antrian: " + size);
    }

    public void tampilkanDuaTerdepan() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("\n2 Antrian Terdepan:");
        System.out.println("NIM - NAMA - PRODI - KELAS");
        System.out.println("-------------------------");
        for (int i = 0; i < 2 && i < size; i++) {
            int index = (front + i) % max;
            System.out.print((i + 1) + ". ");
            data[index].tampilkanData();
        }
        if (size < 2) {
            System.out.println("(Hanya tersisa " + size + " mahasiswa dalam antrian)");
        }
    }

    public void tampilkanPalingAkhir() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("\nAntrian Paling Belakang:");
        System.out.println("NIM - NAMA - PRODI - KELAS");
        data[rear].tampilkanData();
    }

    public int getJumlahAntrian() {
        return size;
    }

    public int getJumlahDiproses() {
        return jumlahDiproses;
    }

    public int getJumlahBelumProses() {
        return size;
    }

    public boolean isDPAPenuh() {
        return jumlahDiproses >= 30;
    }
}