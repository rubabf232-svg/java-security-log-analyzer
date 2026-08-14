import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        LogAnalyzer analyzer = new LogAnalyzer();

        String filePath = "logs/security.log";

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {
                analyzer.analyzeLine(line);
            }

            analyzer.generateReport();

        } catch (IOException e) {

            System.out.println(
                "Error reading log file: " + e.getMessage()
            );
        }
    }
}