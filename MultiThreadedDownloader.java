import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

/**
 * A simple POJO to represent a single record.
 * In a real application, this would contain more meaningful data.
 */
class Record {
    private final int id;
    private final String data;

    public Record(int id) {
        this.id = id;
        this.data = "Record data for ID " + id;
    }

    @Override
    public String toString() {
        return "Record{" + "id=" + id + ", data='" + data + '\'' + '}';
    }
}

/**
 * A Runnable task that simulates downloading a chunk of records.
 * Each instance of this class will be run by a separate thread.
 */
class RecordDownloader implements Runnable {
    private final int startIndex;
    private final int endIndex;
    private final ConcurrentLinkedQueue<Record> downloadedRecords;
    private final AtomicInteger progressCounter;

    public RecordDownloader(int startIndex, int endIndex, ConcurrentLinkedQueue<Record> downloadedRecords, AtomicInteger progressCounter) {
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.downloadedRecords = downloadedRecords;
        this.progressCounter = progressCounter;
    }

    @Override
    public void run() {
        // Simulate downloading records from a data source (e.g., a database query)
        // In a real scenario, this would be a single query for a range of records.
        // For this example, we just create new Record objects.
        
        System.out.println(String.format("Starting download for chunk: %d to %d on thread %s", startIndex, endIndex, Thread.currentThread().getName()));

        for (int i = startIndex; i < endIndex; i++) {
            downloadedRecords.add(new Record(i));
            
            // Increment the shared progress counter
            int currentProgress = progressCounter.incrementAndGet();
            if (currentProgress % 1000000 == 0) {
                System.out.println(String.format("Downloaded %d records so far.", currentProgress));
            }
        }
        
        System.out.println(String.format("Finished download for chunk: %d to %d", startIndex, endIndex));
    }
}

public class MultiThreadedDownloader {
    // Total number of records to download (4 crore or 40 million)
    private static final int TOTAL_RECORDS = 40_000_000;
    
    // The size of each chunk to be downloaded by a single thread
    private static final int CHUNK_SIZE = 1_000_000; 

    // A thread-safe queue to store all downloaded records
    private static final ConcurrentLinkedQueue<Record> allRecords = new ConcurrentLinkedQueue<>();
    
    // An atomic integer for thread-safe progress tracking
    private static final AtomicInteger progressCounter = new AtomicInteger(0);

    public static void main(String[] args) {
        // Determine the number of chunks and threads needed
        int numberOfChunks = (int) Math.ceil((double) TOTAL_RECORDS / CHUNK_SIZE);
        System.out.println("Total records: " + TOTAL_RECORDS);
        System.out.println("Chunk size: " + CHUNK_SIZE);
        System.out.println("Number of chunks (threads): " + numberOfChunks);
        
        // Create a fixed-size thread pool
        ExecutorService executor = Executors.newFixedThreadPool(numberOfChunks);

        long startTime = System.currentTimeMillis();

        // Submit tasks to the thread pool
        for (int i = 0; i < numberOfChunks; i++) {
            int startIndex = i * CHUNK_SIZE;
            int endIndex = Math.min(startIndex + CHUNK_SIZE, TOTAL_RECORDS);
            executor.submit(new RecordDownloader(startIndex, endIndex, allRecords, progressCounter));
        }

        // Shutdown the executor and wait for all tasks to complete
        executor.shutdown();
        try {
            // Await termination for a reasonable time, in case of issues.
            if (!executor.awaitTermination(60, TimeUnit.MINUTES)) {
                System.err.println("Executor did not terminate in the specified time.");
            }
        } catch (InterruptedException e) {
            System.err.println("Main thread interrupted while waiting for tasks to complete.");
            Thread.currentThread().interrupt();
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("\nAll downloads finished!");
        System.out.println("Total records downloaded: " + allRecords.size());
        System.out.println(String.format("Downloaded %d records in %d ms", allRecords.size(), duration));
        
        // Verify that all records were downloaded
        if (allRecords.size() == TOTAL_RECORDS) {
            System.out.println("Verification successful: All records downloaded.");
        } else {
            System.out.println("Verification failed: Record count mismatch.");
        }
    }
}