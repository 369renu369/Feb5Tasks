public class Task7 {
     public static void main(String[] args) {

        double usedCPU = 85.5;       
        double totalCPU = 120.0;    

        double usedMemory = 400.0;   
        double totalMemory = 512.0; 

        double cpuUsagePercent = (usedCPU / totalCPU) * 100;
        double memoryUsagePercent = (usedMemory / totalMemory) * 100;

        System.out.println("CPU Usage: " + cpuUsagePercent + "%");
        System.out.println("Memory Usage: " + memoryUsagePercent + "%");
    }
}
