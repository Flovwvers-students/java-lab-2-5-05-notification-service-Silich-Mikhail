package notification;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class NotificationChecks {
    private static final int SINGLE_FORMAT_CALL = 1;

    private NotificationChecks() {
    }

    public static void main(String[] arguments) {
        List<String> expected = List.of(
                "Первая рассылка",
                "Анна, Email — Доставлено (anna@example.com): Перенос пары: Пара перенесена в аудиторию 304",
                "Анна, SMS — Ошибка доставки: Не указан номер телефона",
                "Борис, Email — Пропущено",
                "Борис, SMS — Доставлено (+70000000000): Перенос пары: Пара перенесена в аудиторию 304",
                "",
                "Вторая рассылка",
                "Анна, Email — Доставлено (anna@example.com): Напоминание: "
                        + "Срок сдачи работы „Лабораторная № 5“ — 13 ноября",
                "Анна, SMS — Ошибка доставки: Не указан номер телефона",
                "Анна, Push — Пропущено",
                "Борис, Email — Пропущено",
                "Борис, SMS — Доставлено (+70000000000): Напоминание: Срок сдачи работы „Лабораторная № 5“ — 13 ноября",
                "Борис, Push — Доставлено (boris): Напоминание: Срок сдачи работы „Лабораторная № 5“ — 13 ноября");
        check(capture(() -> Main.main(new String[0])).equals(expected), "Текст и порядок двух рассылок");
        checkContactFailures();
        System.out.println("Оба сценария Main, отсутствующие контакты и однократное форматирование проверены");
    }

    private static void checkContactFailures() {
        List<NotificationChannel> channels = List.of(new EmailChannel(), new SmsChannel(), new PushChannel());
        Set<String> preferences = new HashSet<>(List.of("Email", "SMS", "Push"));
        User missing = new User(null, "Без контактов", " ", null, preferences);
        preferences.clear();
        User ready = new User("ready", "С контактом", null, null, Set.of("SMS", "Push"));
        CountingNotification notification = new CountingNotification();
        NotificationService service = new NotificationService();
        List<String> expected = List.of(
                "Без контактов, Email — Ошибка доставки: Не указан адрес электронной почты",
                "Без контактов, SMS — Ошибка доставки: Не указан номер телефона",
                "Без контактов, Push — Ошибка доставки: Не указан идентификатор пользователя",
                "С контактом, Email — Пропущено",
                "С контактом, SMS — Ошибка доставки: Не указан номер телефона",
                "С контактом, Push — Доставлено (ready): Проверка: Текст");
        check(capture(() -> service.broadcast(List.of(missing, ready), notification, channels)).equals(expected),
                "Обход продолжается после каждой ошибки");
        check(notification.getFormatCalls() == SINGLE_FORMAT_CALL, "Текст формируется один раз");
    }

    private static List<String> capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();

        try (PrintStream output = new PrintStream(bytes, false, StandardCharsets.UTF_8)) {
            System.setOut(output);
            action.run();
        } finally {
            System.setOut(original);
        }

        return bytes.toString(StandardCharsets.UTF_8).lines().toList();
    }

    private static void check(boolean passed, String label) {
        if (!passed) {
            throw new AssertionError(label);
        }
    }

    private static final class CountingNotification extends Notification {
        private int formatCalls;

        private CountingNotification() {
            super("Проверка");
        }

        private int getFormatCalls() {
            return formatCalls;
        }

        @Override
        protected String formatBody() {
            formatCalls++;
            return "Текст";
        }
    }
}
