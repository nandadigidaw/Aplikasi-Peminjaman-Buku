import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan NIM: ");
        String nim = sc.nextLine();

        System.out.print("Masukkan Nama: ");
        String nama = sc.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        System.out.print("Berapa buku yang dipinjam? ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nBuku ke-" + (i + 1));
            System.out.print("ISBN  : ");
            String isbn = sc.nextLine();
            System.out.print("Judul : ");
            String judul = sc.nextLine();

            mhs.pinjam(new Buku(isbn, judul));
        }

        String garis = "------------------------------------------------------------------------------";

        System.out.println("=============================================================================");
        System.out.printf("NIM   : %s\n", mhs.getNim());
        System.out.printf("Nama  : %s\n", mhs.getNama());
        System.out.println(garis);

        System.out.printf("| %-3s | %-20s | %-45s |\n", 
            "No", "ISBN", "Judul Buku");
        System.out.println(garis);

        int no = 1;
        for (Buku b : mhs.getDaftarBuku()) {
            System.out.printf("| %-3d | %-20s | %-45s |\n",
                no++, b.getIsbn(), b.getJudul());
        }

        System.out.println(garis);
        sc.close();
    }
}


