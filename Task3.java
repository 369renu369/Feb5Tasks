public class Task3 {
    public static void main(String[] args) {

        
        double threshold = 100.0;   
        boolean featureFlag = true; 

        double THRESHOLD_LIMIT = 80.0;

        if (threshold > THRESHOLD_LIMIT) {
            System.out.println("Warning: Threshold exceeds the limit! (" + threshold + " > " + THRESHOLD_LIMIT + ")");
        }

        System.out.println("Configuration Loaded:");
        System.out.println("Threshold: " + threshold);
        System.out.println("Feature Flag: " + featureFlag);
    }
}
