package notification;

public final class SmsChannel implements NotificationChannel {
    @Override
    public String id() {
        return "SMS";
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String recipient = user.getPhone();

        if (recipient == null || recipient.isBlank()) {
            throw new NotificationDeliveryException("Не указан номер телефона");
        }

        System.out.printf("%s, %s — Доставлено (%s): %s%n", user.getName(), id(), recipient, message);
    }
}
