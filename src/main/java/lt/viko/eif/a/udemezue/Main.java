package lt.viko.eif.a.udemezue;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Main program class.
 *
 * Demonstrates:
 * - Multithreading
 * - Thread pool usage
 * - Parallel file processing
 * - Execution time measurement
 */
public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        // Folder containing text files
        String folderPath = "input_files";

        // Word to search in files
        String keyword = "java";

        /*
         * Number of threads.
         * Change this value to compare performance.
         */
        int numberOfThreads = 4;

        // Show current working directory
        System.out.println("Working directory:");
        System.out.println(System.getProperty("user.dir"));

        // Open folder
        File folder = new File(folderPath);

        // Get all files from folder
        File[] files = folder.listFiles();

        // Validation checks
        if (!folder.exists()) {
            System.out.println("Folder does not exist!");
            return;
        }

        if (!folder.isDirectory()) {
            System.out.println("Path is not a directory!");
            return;
        }

        if (files == null || files.length == 0) {
            System.out.println("No files found in directory!");
            return;
        }

        // Create fixed thread pool
        ExecutorService executor =
                Executors.newFixedThreadPool(numberOfThreads);

        // Shared result list
        List<String> results = new ArrayList<>();

        // Start timer
        long startTime = System.currentTimeMillis();

        // Submit tasks into thread pool
        for (File file : files) {

            if (file.isFile()) {

                executor.execute(
                        new FileSearchTask(
                                file,
                                keyword,
                                results
                        )
                );
            }
        }

        // Stop accepting new tasks
        executor.shutdown();

        // Wait until all threads finish
        executor.awaitTermination(1, TimeUnit.HOURS);

        // End timer
        long endTime = System.currentTimeMillis();

        // Save results to output file
        ResultWriter.write(
                "output/result.txt",
                results
        );

        // Print total execution time
        System.out.println(
                "\nExecution time: "
                        + (endTime - startTime)
                        + " ms"
        );

        System.out.println(
                "Results written to output/result.txt"
        );
    }
}