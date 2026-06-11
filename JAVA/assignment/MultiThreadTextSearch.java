package assignment;

class SearchWorker extends Thread {
    private String[] textData;
    private int startIndex;
    private int endIndex;
    private String targetWord;

    public SearchWorker(String name, String[] textData, int startIndex, int endIndex, String targetWord) {
        super(name);
        this.textData = textData;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.targetWord = targetWord;
    }

    @Override
    public void run() {
        System.out.println(getName() + " is searching from index " + startIndex + " to " + (endIndex - 1) + "...");
        boolean found = false;

        for (int i = startIndex; i < endIndex; i++) {
            // Simulating some processing time to easily demonstrate parallel speedup
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted.");
            }

            if (textData[i].equals(targetWord)) {
                System.out.println(">>> " + getName() + " FOUND the word '" + targetWord + "' at index " + i + "!");
                found = true;
                break; // Stop searching this chunk if found
            }
        }

        if (!found) {
            System.out.println(getName() + " finished searching. Word not found in this chunk.");
        }
    }
}

public class MultiThreadTextSearch {

    public static void main(String[] args){
        // 1. Prepare dummy data
        int dataSize = 4000; 
        String[] textData = new String[dataSize];
        for (int i = 0; i < dataSize; i++) {
            textData[i] = "word" + i;
        }
        // Plant the target word
        String targetWord = "EUREKA";
        textData[3500] = targetWord;

        int numThreads = 4;
        int chunkSize = dataSize / numThreads;

        System.out.println("Starting search for '" + targetWord + "' using " + numThreads + " threads...");
        long startTime = System.currentTimeMillis();

        SearchWorker[] threads = new SearchWorker[numThreads];

        // 2. Create and start threads, breaking the workload into independent chunks
        for (int i = 0; i < numThreads; i++) {
            int start = i * chunkSize;
            // Ensure the last thread goes all the way to the end in case of uneven division
            int end = (i == numThreads - 1) ? dataSize : start + chunkSize;
            
            threads[i] = new SearchWorker("Thread-" + (i + 1), textData, start, end, targetWord);
            threads[i].start();
        }

        // 3. Wait for all threads to finish processing their chunks
        for (int i = 0; i < numThreads; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted.");
            }
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Search completed in " + (endTime - startTime) + " ms.");
    }
    
}
