package src;
public class Payment {
    public void process() {
        Auth auth = new Auth();
        // Calling the old signature (missing the new boolean parameter)
        boolean isValid = auth.verifyToken("user-token-123"); 
        System.out.println("Processing payment..." + isValid);
    }
}