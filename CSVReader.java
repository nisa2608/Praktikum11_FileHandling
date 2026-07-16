import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {
    public static void main(String[] args) {

        String file = "students.csv";
        int jumlahBaris = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {
                jumlahBaris++;
                System.out.println(line);
            }

            System.out.println("Jumlah baris: " + (jumlahBaris - 1));

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}