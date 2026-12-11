package notification;

public final class PushChannel implements NotificationChannel {
    @Override
    public String id() {
        return "Push";
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String recipient = user.getId();

        if (recipient == null || recipient.isBlank()) {
            throw new NotificationDeliveryException("Не указан идентификатор пользователя");
        }

        System.out.printf("%s, %s — Доставлено (%s): %s%n", user.getName(), id(), recipient, message);
    }
}
