import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CSVWriter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try (FileWriter writer = new FileWriter("students.csv", true)) {

            System.out.print("Masukkan NIM: ");
            String nim = input.nextLine();

            System.out.print("Masukkan Nama: ");
            String nama = input.nextLine();

            System.out.print("Masukkan Umur: ");
            String umur = input.nextLine();

            System.out.print("Masukkan Prodi: ");
            String prodi = input.nextLine();

            writer.write(nim + "," + nama + "," + umur + "," + prodi + "\n");

            System.out.println("Data berhasil ditambahkan");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        input.close();
    }
}