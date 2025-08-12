import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RealTimeProcessor {
    public static void main(String[] args) {
        // Simulated large dataset
        int[] data = new int[1_000_000];
        for (int i = 0; i < data.length; i++) {
            data[i] = i; // Fill the array with values
        }

        // Number of logical processors to use
        int numProcessors = 4;

        // Calculate the size of each chunk
        int chunkSize = data.length / numProcessors;

        // Create a thread pool with 4 threads
        ExecutorService executor = Executors.newFixedThreadPool(numProcessors);

        // Process each chunk in a separate thread
        for (int i = 0; i < numProcessors; i++) {
            final int start = i * chunkSize;
            final int end = (i == numProcessors - 1) ? data.length : start + chunkSize;

            // Submit the chunk processing task
            executor.submit(() -> processChunk(data, start, end));
        }

        // Shut down the executor
        executor.shutdown();
    }

    // Simulate processing a chunk of data
    private static void processChunk(int[] data, int start, int end) {
        System.out.println("Processing chunk from " + start + " to " + end + 
                           " on thread: " + Thread.currentThread().getName());
        long sum = 0;
        for (int i = start; i < end; i++) {
            sum += Math.sqrt(data[i]); // Example of computation
        }
        System.out.println("Sum of chunk from " + start + " to " + end + " is " + sum);
    }
}
