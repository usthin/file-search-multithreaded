package lt.viko.eif.a.udemezue;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 * Handles file reading and keyword searching.
 */
public class FileSearcher {

    /**
     * Searches for keyword inside a file.
     *
     * @param file file to search
     * @param keyword keyword to find
     * @return true if keyword exists
     */
    public static boolean search(File file, String keyword) {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            // Read file line by line
            while ((line = reader.readLine()) != null) {

                /*
                 * Artificial delay.
                 * Makes multithreading easier to observe.
                 */
                Thread.sleep(100);

                // Show active thread and current file
                System.out.println(
                        Thread.currentThread().getName()
                                + " scanning file: "
                                + file.getName()
                );

                // Check if keyword exists
                if (line.contains(keyword)) {
                    return true;
                }
            }

        } catch (IOException | InterruptedException e) {

            System.out.println(
                    "Error reading file: " + file.getName()
            );
        }

        return false;
    }
}