public class Task8 {
    public static void main(String[] args) {

        String action = "restart"; 

        switch(action.toLowerCase()) {
            case "start":
                System.out.println("Service Started Successfully!");
                break;
                
            case "stop":
                System.out.println("Service Stopped Successfully!");
                break;
                
            case "restart":
                System.out.println("Service Restarted Successfully!");
                break;
                
            default:
                System.out.println("Invalid Action! Please choose start, stop, or restart.");
        }
    }
}
