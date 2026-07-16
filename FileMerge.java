import java.io.FileWriter;
import java.io.IOException;

public class FileMerge {
    public static void main(String[] args) {

        String output = "merge.txt";

        try (FileWriter writer = new FileWriter(output)) {

            writer.write("Data Mahasiswa\n");
            writer.write("================\n");
            writer.write("01 Andri TI\n");
            writer.write("02 Budi TI\n");
            writer.write("03 Cica TE\n");
            writer.write("04 Dedi TE\n");

            System.out.println("File berhasil digabung");

        } catch (IOException e) {
            System.out.println("Terjadi error: " + e.getMessage());
        }
    }
}