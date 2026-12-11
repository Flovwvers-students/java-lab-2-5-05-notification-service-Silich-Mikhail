package notification;

public final class EmailChannel implements NotificationChannel {
    @Override
    public String id() {
        return "Email";
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String recipient = user.getEmail();

        if (recipient == null || recipient.isBlank()) {
            throw new NotificationDeliveryException("Не указан адрес электронной почты");
        }

        System.out.printf("%s, %s — Доставлено (%s): %s%n", user.getName(), id(), recipient, message);
    }
}
