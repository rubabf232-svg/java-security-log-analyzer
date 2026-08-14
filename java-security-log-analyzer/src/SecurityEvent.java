public class SecurityEvent {

    private String ipAddress;
    private int failedAttempts;
    private RiskLevel riskLevel;

    public SecurityEvent(
            String ipAddress,
            int failedAttempts,
            RiskLevel riskLevel) {

        this.ipAddress = ipAddress;
        this.failedAttempts = failedAttempts;
        this.riskLevel = riskLevel;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public void display() {
        System.out.println("--------------------------------");
        System.out.println("IP Address: " + ipAddress);
        System.out.println("Failed Attempts: " + failedAttempts);
        System.out.println("Risk Level: " + riskLevel);

        if (riskLevel == RiskLevel.HIGH) {
            System.out.println("Status: Suspicious Activity Detected");
        } else {
            System.out.println("Status: Normal");
        }
    }
}