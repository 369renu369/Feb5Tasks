public class Task10 {
    public static void main(String[] args) {

        int[] records = {1, 1, 0, 1, -1, 1};

        for (int i = 0; i < records.length; i++) {

            if (records[i] == 0) {
                System.out.println("Skipping invalid record at index " + i);
                continue; 
            }

            if (records[i] == -1) {
                System.out.println("Critical error at index " + i + ". Stopping job!");
                break; 
            }

            System.out.println("Processing record at index " + i);
        }

        System.out.println("Job finished.");
    }
}
