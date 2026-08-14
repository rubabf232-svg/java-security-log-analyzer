import java.util.HashMap;
import java.util.Map;

public class LogAnalyzer {

    private Map<String, Integer> failedAttempts = new HashMap<>();

    public void analyzeLine(String line) {

        if (!line.contains("LOGIN_FAILED")) {
            return;
        }

        String[] parts = line.split(" ");

        for (String part : parts) {

            if (part.startsWith("IP=")) {

                String ip = part.substring(3);

                failedAttempts.put(
                    ip,
                    failedAttempts.getOrDefault(ip, 0) + 1
                );
            }
        }
    }

    public void generateReport() {

        System.out.println("\n===== SECURITY REPORT =====");

        if (failedAttempts.isEmpty()) {
            System.out.println("No failed login attempts found.");
            return;
        }

        for (Map.Entry<String, Integer> entry :
                failedAttempts.entrySet()) {

            String ip = entry.getKey();
            int attempts = entry.getValue();

            RiskLevel risk;

            if (attempts >= 5) {
                risk = RiskLevel.HIGH;
            } else if (attempts >= 3) {
                risk = RiskLevel.MEDIUM;
            } else {
                risk = RiskLevel.LOW;
            }

            SecurityEvent event =
                    new SecurityEvent(ip, attempts, risk);

            event.display();
        }
    }
}