/**
 * Name: Phoebe Asase
 * Student ID: 22451642
 */
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(175); // > 160 chars -> 2 segments (GHS 0.10)

        service.add(new SmsNotification("0241234567", "Mid-semester exams start next Monday."));
        service.add(new SmsNotification("0209876543", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Lab submission reminder."));
        service.add(new PushNotification("tok_device_998877", "New grades have been posted."));
        service.add(new EmailNotification("invalid-email", "This should fail validation."));

        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("--- Scheduling ---");
        service.scheduleAll("2026-12-28 08:00");
    }
}