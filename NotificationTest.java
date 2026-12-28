// Name: Claudia Lartey | ID: 22465615 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start Monday."));
        service.add(new SmsNotification("0209876543", "Please register your courses. ".repeat(7)));
        service.add(new EmailNotification("student@example.com", "Your results are now available on the portal."));
        service.add(new EmailNotification("wrong-address", "Hello"));
        service.add(new PushNotification("tok_abc123456", "New notice from the faculty."));

        System.out.printf("Total cost: GHS %.2f%n", service.sendAll());
        service.scheduleAll("2027-01-11 08:00");
    }
}
