package notification;

import java.util.List;

public final class NotificationService {
    public void broadcast(List<User> users, Notification notification, List<NotificationChannel> channels) {
        String message = notification.format();

        for (User user : users) {
            for (NotificationChannel channel : channels) {
                deliver(user, channel, message);
            }
        }
    }

    private void deliver(User user, NotificationChannel channel, String message) {
        String channelId = channel.id();

        if (!user.isNotificationEnabled(channelId)) {
            System.out.printf("%s, %s — Пропущено%n", user.getName(), channelId);
            return;
        }

        try {
            channel.send(user, message);
        } catch (NotificationDeliveryException exception) {
            System.out.printf("%s, %s — Ошибка доставки: %s%n", user.getName(), channelId, exception.getMessage());
        }
    }
}
