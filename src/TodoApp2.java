import java.util.ArrayList;
import java.util.Scanner;

/**
 * <b>TodoApp2</b> adalah aplikasi sederhana berbasis console
 * yang digunakan untuk mencatat, menampilkan, dan menghapus daftar tugas (To-Do List).
 * <p>
 * Program ini menyediakan menu interaktif bagi pengguna untuk:
 * <ul>
 *     <li>Menambah tugas baru</li>
 *     <li>Melihat daftar tugas</li>
 *     <li>Menghapus tugas berdasarkan nomor</li>
 *     <li>Keluar dari aplikasi</li>
 * </ul>
 *
 * Aplikasi ini menggunakan {@link ArrayList} untuk menyimpan daftar tugas
 * dan {@link Scanner} untuk menerima input pengguna.
 *
 * @author Ahmad
 * @version 1.0
 */
public class TodoApp2 {

    /**
     * Konstanta yang berisi teks menu untuk menambah tugas.
     */
    public static final String TAMBAH_TUGAS = "1. Tambah Tugas";

    /**
     * Struktur data untuk menyimpan daftar tugas dalam bentuk list.
     */
    public static ArrayList<String> taskList = new ArrayList<>();

    /**
     * Objek Scanner untuk membaca input pengguna melalui console.
     */
    public static Scanner scanner = new Scanner(System.in);

    /**
     * Metode utama (entry point) aplikasi To-Do List.
     * Menampilkan menu utama dan menjalankan fungsi sesuai pilihan pengguna.
     *
     * @param args argumen baris perintah (tidak digunakan dalam program ini)
     */
    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            printMenu();

            int choice = scanner.nextInt();
            scanner.nextLine(); // Mengonsumsi newline

            if (choice == 1) {
                addTodo();
            } else if (choice == 2) {
                viewTodo();
            } else if (choice == 3) {
                deleteTodo();
            } else if (choice == 4) {
                running = false;
                System.out.println("Terima kasih! Sampai jumpa.");
            } else {
                System.out.println("Opsi tidak valid. Silakan coba lagi.");
            }
        }

        // Catatan: scanner tidak ditutup karena bisa menyebabkan error pada System.in
    }

    /**
     * Menampilkan daftar tugas yang sudah ditambahkan.
     * Jika belum ada tugas, maka menampilkan pesan bahwa daftar kosong.
     */
    private static void viewTodo() {
        System.out.println("\n--- DAFTAR TUGAS ---");
        System.out.println("Kode");
        if (taskList.isEmpty()) {
            System.out.println("Daftar tugas kosong!");
        } else {
            int i = 1;
            for (String t : taskList) {
                System.out.println(i + ". " + t);
                i++;
            }
        }
        System.out.println("--------------------\n");
    }

    /**
     * Menambahkan tugas baru ke dalam daftar tugas.
     * Tugas tidak boleh kosong.
     */
    private static void addTodo() {
        System.out.print("Masukkan tugas baru: ");
        String task = scanner.nextLine();
        if (!task.isEmpty()) {
            taskList.add(task);
            System.out.println("Tugas berhasil ditambahkan.");
        } else {
            System.out.println("Tugas tidak boleh kosong!");
        }
    }

    /**
     * Menghapus tugas dari daftar berdasarkan nomor yang dimasukkan pengguna.
     * Jika nomor tidak valid, menampilkan pesan kesalahan.
     */
    private static void deleteTodo() {
        System.out.print("Masukkan nomor tugas yang akan dihapus: ");
        int indexToDelete = scanner.nextInt();
        scanner.nextLine();

        if (indexToDelete > 0 && indexToDelete <= taskList.size()) {
            String removedTask = taskList.remove(indexToDelete - 1);
            System.out.println("Tugas '" + removedTask + "' berhasil dihapus.");
        } else {
            System.out.println("Nomor tugas tidak valid.");
        }
    }

    /**
     * Menampilkan menu utama aplikasi To-Do List ke layar.
     */
    private static void printMenu() {
        System.out.println("====== TO-DO LIST APP ======");
        System.out.println(TAMBAH_TUGAS);
        System.out.println("2. Lihat Semua Tugas");
        System.out.println("3. Hapus Tugas");
        System.out.println("4. Keluar");
        System.out.print("Pilih Opsi: ");
    }
}

/**
 * Kelas MainApp disediakan sebagai placeholder atau kelas tambahan.
 * Saat ini belum memiliki implementasi.
 */
class MainApp {
    // Kelas kosong untuk pengembangan lanjutan
}
