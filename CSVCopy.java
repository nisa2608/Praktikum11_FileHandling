import java.io.*;

public class CSVCopy {
    public static void main(String[] args) {

        String sumber = "students.csv";
        String tujuan = "students_copy.csv";

        try (
            BufferedReader br = new BufferedReader(new FileReader(sumber));
            FileWriter writer = new FileWriter(tujuan)
        ) {

            String line;

            while ((line = br.readLine()) != null) {
                writer.write(line);
                writer.write("\n");
            }

            System.out.println("File berhasil dicopy");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}