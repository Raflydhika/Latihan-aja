import java.util.Scanner;

public class MenuProgram {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.tampilkanMenu();
    }
}

class Menu {
    private Scanner scanner;

    public Menu() {
        scanner = new Scanner(System.in);
    }

    public void tampilkanMenu() {
        int pilihan = -1;

        while (pilihan != 0) {
            System.out.println("=== MENU ===");
            System.out.println("1. Lihat Kelas");
            System.out.println("2. Pilihan 2");
            System.out.println("3. Pilihan 3");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = scanner.nextInt();
            scanner.nextLine(); // Membersihkan karakter baru (\n) setelah membaca nomor

            prosesPilihanMenu(pilihan);
        }

        scanner.close();
        System.out.println("Terima kasih telah menggunakan program ini!");
    }

    private void prosesPilihanMenu(int pilihan) {
        switch (pilihan) {
            case 1:
                System.out.println("Anda memilih pilihan 1");
                // Tambahkan logika atau fungsi yang ingin dijalankan untuk pilihan 1
                tampilkanKelas kelas = new tampilkanKelas();
                kelas.listKelas();

                break;
            case 2:
                System.out.println("Anda memilih pilihan 2");
                // Tambahkan logika atau fungsi yang ingin dijalankan untuk pilihan 2
                break;
            case 3:
                System.out.println("Anda memilih pilihan 3");
                // Tambahkan logika atau fungsi yang ingin dijalankan untuk pilihan 3
                break;
            case 0:
                System.out.println("Keluar dari program...");
                break;
            default:
                System.out.println("Pilihan tidak valid");
        }
    }
}





class tampilkanKelas{
    private Scanner scanner;

    public tampilkanKelas(){
          scanner = new Scanner(System.in);
    }

    public void listKelas(){
            int pilihan = -1;

        while (pilihan != 0) {
            System.out.println("=== MENU ===");
            System.out.println("1. SD");
            System.out.println("2. SMP");
            System.out.println("3. SMA");
            System.out.println("4. Keluar");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");        
        }
        
    }
}

class cetakHello{
    public void sambutan(){
        System.out.println("<====== HELLO SELAMAT DATANG ======>");
        System.out.println("<====== DI PROGRAM ANOMALI ======>");
        System.out.println("<====== DI PROGRAM ANOMALI ======>");
        System.out.println("<====== DI PROGRAM ANOMALI HEHE======>");
    }
}

class anomali{
    public void tuntungSahur(){
        System.out.println("TUNGTUNG SAHUR");
        System.out.println("BALERINA CAPPUCINA");
        System.out.println("YANTO YANTO ");

    }
}