package notification;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Set;

public final class Main {
    private Main() {
    }

    public static void main(String[] arguments) {
        NotificationChannel email = new EmailChannel();
        NotificationChannel sms = new SmsChannel();
        NotificationChannel push = new PushChannel();
        User anna = new User("anna", "Анна", "anna@example.com", null, Set.of(email.id(), sms.id()));
        User boris = new User("boris", "Борис", "boris@example.com", "+70000000000", Set.of(sms.id(), push.id()));
        List<User> users = List.of(anna, boris);
        Notification change = new ClassroomChangeNotification("Перенос пары", "304");
        int dueYear = 2026;
        int dueDay = 13;
        LocalDate dueDate = LocalDate.of(dueYear, Month.NOVEMBER, dueDay);
        Notification deadline = new DeadlineReminderNotification("Напоминание", "Лабораторная № 5", dueDate);
        NotificationService service = new NotificationService();

        System.out.println("Первая рассылка");
        service.broadcast(users, change, List.of(email, sms));
        System.out.println();
        System.out.println("Вторая рассылка");
        service.broadcast(users, deadline, List.of(email, sms, push));
    }
}
