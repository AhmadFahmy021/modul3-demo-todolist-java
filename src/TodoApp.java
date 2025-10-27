import java.util.ArrayList;
import java.util.Scanner;

public class TodoApp {

    // Global variable to store tasks (Poor practice, should be private and managed)
    public static ArrayList<String> taskList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    // Main method is too long and handles too many responsibilities
    public static void main(String[] args) {

        boolean running = true;

        while(running){
            // Printing the menu (Another responsibility)
            System.out.println("====== TO-DO LIST APP ======");
            System.out.println("1. Tambah Tugas");
            System.out.println("2. Lihat Semua Tugas");
            System.out.println("3. Hapus Tugas");
            System.out.println("4. Keluar");
            System.out.print("Pilih Opsi: ");

            // No validation for non-integer input
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if(choice == 1){
                // Responsibility 1: Adding a task
                System.out.print("Masukkan tugas baru: ");
                String task = scanner.nextLine();
                if(!task.isEmpty()){
                    taskList.add(task);
                    System.out.println("Tugas berhasil ditambahkan.");
                } else {
                    System.out.println("Tugas tidak boleh kosong!");
                }
            } else if (choice == 2){
                // Responsibility 2: Displaying tasks
                System.out.println("\n--- DAFTAR TUGAS ---");
                if(taskList.isEmpty()){
                    System.out.println("Daftar tugas kosong!");
                } else {
                    int i = 1;
                    for (String t : taskList) {
                        System.out.println(i + ". " + t);
                        i++;
                    }
                }
                System.out.println("--------------------\n");
            } else if (choice == 3){
                // Responsibility 3: Deleting a task
                System.out.print("Masukkan nomor tugas yang akan dihapus: ");
                // No validation for non-integer input
                int indexToDelete = scanner.nextInt();
                scanner.nextLine();

                // Complex conditional check for index validity
                if(indexToDelete > 0 && indexToDelete <= taskList.size()){
                    String removedTask = taskList.remove(indexToDelete - 1);
                    System.out.println("Tugas '" + removedTask + "' berhasil dihapus.");
                } else {
                    System.out.println("Nomor tugas tidak valid.");
                }
            } else if (choice == 4){
                // Responsibility 4: Exiting the loop
                running = false;
                System.out.println("Terima kasih! Sampai jumpa.");
            } else {
                // Handling invalid input
                System.out.println("Opsi tidak valid. Silakan coba lagi.");
            }
        }

        // Resource leak: Scanner should be closed
    }
}