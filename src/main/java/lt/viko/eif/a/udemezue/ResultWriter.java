package lt.viko.eif.a.udemezue;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * Writes results into output file
 */
public class ResultWriter {

    public static void write(String path, List<String> results) {

        try (FileWriter writer = new FileWriter(path)) {

            for (String line : results) {
                writer.write(line + "\n");
            }

        } catch (IOException e) {
            System.out.println("Error writing results file.");
        }
    }
}