package lt.viko.eif.a.udemezue;

import java.io.File;
import java.util.List;

/**
 * Task executed by a thread from the thread pool.
 *
 * Each thread:
 * 1. Takes one file
 * 2. Searches for the keyword
 * 3. Saves result into shared results list
 */
public class FileSearchTask implements Runnable {

    private final File file;
    private final String keyword;
    private final List<String> results;

    public FileSearchTask(File file, String keyword, List<String> results) {
        this.file = file;
        this.keyword = keyword;
        this.results = results;
    }

    @Override
    public void run() {

        // Get current thread name
        String threadName = Thread.currentThread().getName();

        // Show when thread starts working
        System.out.println(threadName +
                " started processing file: " +
                file.getName());

        // Search keyword inside file
        boolean found = FileSearcher.search(file, keyword);

        // Create result text
        String result =
                "File: " + file.getName() +
                        " | Contains '" + keyword + "': " + found;

        /*
         * synchronized is needed because:
         * Multiple threads access the same ArrayList.
         * Without synchronization race conditions may happen.
         */
        synchronized (results) {
            results.add(result);
        }

        // Show when thread finishes
        System.out.println(threadName +
                " finished processing file: " +
                file.getName());
    }
}