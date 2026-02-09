public class Task5 {
    static int totalLogins = 0; 
    
    String sessionId;           
    Task5(String sessionId) {
        this.sessionId = sessionId;
        totalLogins++;
        System.out.println("Login: " + sessionId + " | Total logins: " + totalLogins);
    }

    public static void main(String[] args) {
        new Task5("S001");
        new Task5("S002");
        new Task5("S003");
    }
}
